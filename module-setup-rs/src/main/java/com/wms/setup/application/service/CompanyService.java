package com.wms.setup.application.service;

import com.wms.commons.exception.ActionFailedException;
import com.wms.commons.exception.NotFoundException;
import com.wms.commons.exception.ValidationFailedException;
import com.wms.setup.application.port.in.CompanyUseCase;
import com.wms.setup.application.port.out.CompanyRepositoryPort;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.company.CompanyCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.company.CompanyResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.company.CompanyUpdateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.mapper.CompanyMapper;
import com.wms.setup.infrastructure.adapter.outbound.persistence.company.entity.CompanyEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class CompanyService implements CompanyUseCase {

    private final CompanyRepositoryPort repo;

    @Transactional
    @Override
    public CompanyResponse create(CompanyCreateRequest request) {
        log.info("Creating new company: {}", request);

        if (repo.existsByCompanyCode(request.getCompanyCode())) {
            throw new ValidationFailedException("Company code already exists");
        }

        if (repo.existsByCompanyName(request.getCompanyName())) {
            throw new ValidationFailedException("Company name already exists");
        }

        CompanyEntity entity = CompanyMapper.toEntity(request);
        CompanyEntity saved = repo.save(entity);

        return CompanyMapper.toResponse(saved);
    }


    @Override
    public CompanyResponse update(Long companyId, CompanyUpdateRequest request) {
        log.info("Updating company with ID: {}", companyId);

        CompanyEntity entity = repo.findById(companyId)
                .orElseThrow(() -> new NotFoundException("Company not found with id: " + companyId));

        if (request.getCompanyCode() != null && !request.getCompanyCode().equals(entity.getCompanyCode())) {
            if (repo.existsByCompanyCode(request.getCompanyCode())) {
                throw new ValidationFailedException("Company code already exists");
            }
        }

        if (request.getCompanyName() != null && !request.getCompanyName().equals(entity.getCompanyName())) {
            if (repo.existsByCompanyName(request.getCompanyName())) {
                throw new ValidationFailedException("Company name already exists");
            }
        }

        CompanyMapper.updateEntity(entity, request);

        CompanyEntity updated = repo.save(entity);
        log.info("Company updated successfully with ID: {}", updated.getCompanyId());

        return CompanyMapper.toResponse(updated);
    }


    @Override
    @Transactional(readOnly = true)
    public CompanyResponse getById(Long companyId) {
        log.info("Fetching company with ID: {}", companyId);

        CompanyEntity entity = repo.findById(companyId)
                .orElseThrow(() -> new NotFoundException("Company not found with id: " + companyId));

        return CompanyMapper.toResponse(entity);
    }


    @Override
    @Transactional(readOnly = true)
    public Page<CompanyResponse> getAll(Pageable pageable) {
        log.info("Fetching all companies with pagination");
        return repo.findAll(pageable)
                .map(CompanyMapper::toResponse);
    }


    @Override
    @Transactional(readOnly = true)
    public Page<CompanyResponse> search(String searchWord, Pageable pageable) {
        log.info("Searching companies with search term: {}", searchWord);
        return repo.search(searchWord, pageable)
                .map(CompanyMapper::toResponse);
    }


    @Transactional
    @Override
    public void softDelete(Long companyId) {
        log.info("Soft deleting user with ID: {}", companyId);

        CompanyEntity entity = repo.findById(companyId)
                .orElseThrow(() -> new NotFoundException("Company not found with ID: " + companyId));

        try {
            repo.delete(entity);
            log.info("Company soft deleted successfully with ID: {}", companyId);
        } catch (Exception ex) {
            log.error("Company softDelete: ", ex);
            throw new ActionFailedException("User delete failed");
        }
    }


}

