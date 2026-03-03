package com.wms.warehouse.application.service;

import com.wms.warehouse.application.port.in.NonComplianceUseCase;
import com.wms.warehouse.application.port.out.NonComplianceRepoPort;
import com.wms.warehouse.application.port.out.RequisitionRepoPort;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.noncompliance.NonComplianceCreateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.noncompliance.NonComplianceResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.noncompliance.NonComplianceUpdateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.notification.*;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.noncompliance.entity.NonComplianceEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.noncompliance.enums.NonComplianceStatus;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.requisition.entity.RequisitionEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class NonComplianceService implements NonComplianceUseCase {

    private final NonComplianceRepoPort repoPort;
    private final RequisitionRepoPort requisitionRepo;

    @Override
    @Transactional
    public NonComplianceResponse create(NonComplianceCreateRequest request) {

        log.info("Creating NC with code: {}", request.getNcCode());

        if (repoPort.existsByNcCode(request.getNcCode())) {
            throw new IllegalArgumentException("NC code already exists");
        }

        // Validate Requisition
        Integer requisitionId = Math.toIntExact(request.getReqId());

        RequisitionEntity requisition = requisitionRepo.findById(requisitionId)
                .orElseThrow(() -> new IllegalArgumentException("Requisition not found"));

        NonComplianceEntity entity = new NonComplianceEntity();

        entity.setNcCode(request.getNcCode().toUpperCase());
        entity.setNcFrom(request.getNcFrom());
        entity.setRequisition(requisition);
        entity.setManufactureId(request.getManufactureId());
        entity.setMaterialId(request.getMaterialId());
        entity.setUomId(request.getUomId());
        entity.setTotalContainer(request.getTotalContainer());
        entity.setWeightPerContainer(request.getWeightPerContainer());

        // Auto calculate if not provided
        if (request.getTotalWeight() != null) {
            entity.setTotalWeight(request.getTotalWeight());
        } else if (request.getTotalContainer() != null && request.getWeightPerContainer() != null) {
            entity.setTotalWeight(
                    request.getTotalContainer() * request.getWeightPerContainer()
            );
        }

        entity.setQcDate(request.getQcDate());
        entity.setNcType(request.getNcType());
        entity.setDescription(request.getDescription());
        entity.setInspectById(request.getInspectById());

        // Enum conversion
        if (request.getStatus() != null) {
            entity.setStatus(NonComplianceStatus.fromCode(request.getStatus()));
        } else {
            entity.setStatus(NonComplianceStatus.PENDING);
        }

        log.info("NC created successfully with ID: {}", entity.getNcId());

        return toResponse(repoPort.save(entity));
    }

    // IMPLEMENTED UPDATE METHOD
    @Override
    @Transactional
    public NonComplianceResponse update(Long ncId, NonComplianceUpdateRequest request) {

        log.info("Updating NC with ID: {}", ncId);

        NonComplianceEntity entity = repoPort.findById(ncId)
                .orElseThrow(() -> new IllegalArgumentException("NonCompliance not found"));

        if (request.getNcFrom() != null)
            entity.setNcFrom(request.getNcFrom());

        if (request.getTotalContainer() != null)
            entity.setTotalContainer(request.getTotalContainer());

        if (request.getWeightPerContainer() != null)
            entity.setWeightPerContainer(request.getWeightPerContainer());

        if (entity.getTotalContainer() != null && entity.getWeightPerContainer() != null) {
            entity.setTotalWeight(
                    entity.getTotalContainer() * entity.getWeightPerContainer()
            );
        }

        if (request.getQcDate() != null)
            entity.setQcDate(request.getQcDate());

        if (request.getNcType() != null)
            entity.setNcType(request.getNcType());

        if (request.getDescription() != null)
            entity.setDescription(request.getDescription());

        if (request.getStatus() != null) {
            entity.setStatus(NonComplianceStatus.fromCode(request.getStatus()));
        }

        log.info("NC updated successfully with ID: {}", ncId);

        return toResponse(repoPort.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public NonComplianceResponse getById(Long ncId) {

        log.info("Fetching NC with ID: {}", ncId);

        NonComplianceEntity entity = repoPort.findById(ncId)
                .orElseThrow(() -> new IllegalArgumentException("NonCompliance not found"));

        return toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<NonComplianceResponse> getAll(Pageable pageable, String searchTerm) {

        log.info("Fetching all NC with page: {}, size: {}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        Page<NonComplianceEntity> page =
                (searchTerm == null || searchTerm.isBlank())
                        ? repoPort.findAll(pageable)
                        : repoPort.search(searchTerm, pageable);

        return page.map(this::toResponse);
    }

    @Override
    @Transactional
    public void softDelete(Long ncId) {

        log.info("Deleting NC with ID: {}", ncId);
        repoPort.deleteById(ncId);
    }

    // Proper Enum → Integer conversion
    private NonComplianceResponse toResponse(NonComplianceEntity entity) {

        NonComplianceResponse response = new NonComplianceResponse();

        response.setNcId(entity.getNcId());
        response.setNcCode(entity.getNcCode());
        response.setNcFrom(entity.getNcFrom());
        response.setReqId(entity.getRequisition().getReqId());
        response.setManufactureId(entity.getManufactureId());
        response.setMaterialId(entity.getMaterialId());
        response.setUomId(entity.getUomId());
        response.setTotalContainer(entity.getTotalContainer());
        response.setWeightPerContainer(entity.getWeightPerContainer());
        response.setTotalWeight(entity.getTotalWeight());
        response.setQcDate(entity.getQcDate());
        response.setNcType(entity.getNcType());
        response.setDescription(entity.getDescription());
        response.setInspectById(entity.getInspectById());

        // Enum → Integer
        response.setStatus(
                entity.getStatus() != null
                        ? entity.getStatus().getCode()
                        : null
        );

        return response;
    }
}