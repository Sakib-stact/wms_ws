package com.wms.audit.domain.service;

import com.wms.audit.infrastucture.adapter.outbound.persistance.entity.ActivityLogEntity;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Service for generating blockchain-based hashes for tamper-proof activity logs.
 * Uses SHA-256 hashing algorithm to create hash chains.
 */
public class BlockchainHashService {

    private static final String HASH_ALGORITHM = "SHA-256";

    public String generateHash(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance(HASH_ALGORITHM);
            byte[] hashBytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            return bytesToHex(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 algorithm not available", e);
        }
    }

    public String generateBlockHash(
            Integer companyId,
            Long userId,
            String method,
            String uri,
            String queryString,
            String requestBody,
            Integer statusCode,
            String responseBody,
            java.time.Instant timestamp,
            Long blockNumber,
            String previousHash
    ) {
        String data = String.format("%s|%s|%s|%s|%s|%s|%s|%s|%s|%d|%s",
                companyId != null ? companyId.toString() : "",
                userId != null ? userId.toString() : "",
                method != null ? method : "",
                uri != null ? uri : "",
                queryString != null ? queryString : "",
                requestBody != null ? requestBody : "",
                statusCode != null ? statusCode.toString() : "",
                responseBody != null ? responseBody : "",
                timestamp != null ? timestamp.toString() : "",
                blockNumber != null ? blockNumber : 0L,
                previousHash != null ? previousHash : ""
        );
        return generateHash(data);
    }

    public boolean verifyHash(ActivityLogEntity activityLog) {
        String expectedHash = generateBlockHash(
                activityLog.getCompanyId(),
                activityLog.getEntryBy(),
                activityLog.getMethod(),
                activityLog.getUri(),
                activityLog.getQueryString(),
                activityLog.getRequestBody(),
                activityLog.getStatusCode(),
                activityLog.getResponseBody(),
                activityLog.getCreatedAt(),
                activityLog.getBlockNumber(),
                activityLog.getPreviousHash()
        );
        return expectedHash.equals(activityLog.getCurrentHash());
    }

    private String bytesToHex(byte[] bytes) {
        StringBuilder hexString = new StringBuilder();
        for (byte b : bytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }
}

