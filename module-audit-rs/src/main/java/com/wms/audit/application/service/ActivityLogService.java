package com.wms.audit.application.service;

import com.wms.audit.domain.service.BlockchainHashService;
import com.wms.audit.infrastucture.adapter.inbound.rest.dto.ActivityLogRequest;
import com.wms.audit.infrastucture.adapter.outbound.persistance.entity.ActivityLogEntity;
import com.wms.audit.infrastucture.adapter.outbound.persistance.repo.ActivityLogJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@Slf4j
@RequiredArgsConstructor
public class ActivityLogService {

    private final ActivityLogJpaRepository repository;
    private final BlockchainHashService blockchainHashService;

    private static final String GENESIS_HASH =
            "0000000000000000000000000000000000000000000000000000000000000000";

    /**
     * Saves one activity log entry.
     * Called by the Kafka consumer thread - already async from the web request.
     * No @Async needed; the Kafka listener runs on its own thread pool.
     * Synchronized to prevent hash-chain race conditions across concurrent partitions.
     */
    @Transactional
    public synchronized void log(ActivityLogRequest request) {
        try {
            ActivityLogEntity lastBlock = repository.findLatestBlock().orElse(null);

            Long   blockNumber  = (lastBlock == null) ? 1L : lastBlock.getBlockNumber() + 1;
            String previousHash = (lastBlock == null) ? GENESIS_HASH : lastBlock.getCurrentHash();
            Instant now         = Instant.now();

            String currentHash = blockchainHashService.generateBlockHash(
                    request.getCompanyId(),
                    request.getUserId(),
                    request.getMethod(),
                    request.getUri(),
                    request.getQueryString(),
                    request.getRequestBody(),
                    request.getStatusCode(),
                    request.getResponseBody(),
                    now,
                    blockNumber,
                    previousHash
            );

            ActivityLogEntity entity = new ActivityLogEntity();
            entity.setMethod(request.getMethod());
            entity.setUri(request.getUri());
            entity.setQueryString(request.getQueryString());
            entity.setRequestBody(request.getRequestBody());
            entity.setStatusCode(request.getStatusCode());
            entity.setResponseBody(request.getResponseBody());
            entity.setIpAddress(request.getIpAddress());
            entity.setUserAgent(request.getUserAgent());
            entity.setBlockNumber(blockNumber);
            entity.setPreviousHash(previousHash);
            entity.setCurrentHash(currentHash);

            repository.save(entity);
            log.debug("Activity log saved: block={}, uri={}", blockNumber, request.getUri());

        } catch (Exception e) {
            log.error("Failed to save activity log for uri={}: {}", request.getUri(), e.getMessage(), e);
            throw e;
        }
    }
}