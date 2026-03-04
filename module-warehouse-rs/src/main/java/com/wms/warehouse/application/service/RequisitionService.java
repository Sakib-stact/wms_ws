package com.wms.warehouse.application.service;

import com.wms.warehouse.application.port.in.RequisitionUseCase;
import com.wms.warehouse.application.port.out.RequisitionRepoPort;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisition.RequisitionCreateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisition.RequisitionResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisition.RequisitionUpdateRequest;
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
public class RequisitionService implements RequisitionUseCase {

    private final RequisitionRepoPort repoPort;

    @Override
    @Transactional
    public RequisitionResponse create(RequisitionCreateRequest request) {

        log.info("Creating Requisition with reqNo: {}", request.getReqNo());

        if (repoPort.existsByReqNo(request.getReqNo())) {
            throw new IllegalArgumentException("Requisition number already exists");
        }

        RequisitionEntity entity = new RequisitionEntity();
        entity.setReqNo(request.getReqNo().toUpperCase());
        entity.setMaterialId(request.getMaterialId());
        entity.setReqQty(request.getReqQty());
        entity.setUomId(request.getUomId());
        entity.setPriorityId(request.getPriorityId());
        entity.setPrefRcvDate(request.getPrefRcvDate());
        entity.setPrefManufactureId(request.getPrefManufactureId());
        entity.setPrefCountryId(request.getPrefCountryId());
        entity.setAdditionalNote(request.getAdditionalNote());
        entity.setLastStatus(1);

        log.info("Requisition created successfully with ID: {}", entity.getReqId());

        return toResponse(repoPort.save(entity));
    }

    @Override
    @Transactional
    public RequisitionResponse update(Integer reqId, RequisitionUpdateRequest request) {

        log.info("Updating Requisition with ID: {}", reqId);

        RequisitionEntity existing = repoPort.findById(reqId)
                .orElseThrow(() -> new IllegalArgumentException("Requisition not found"));

        if (request.getReqNo() != null) existing.setReqNo(request.getReqNo());
        if (request.getMaterialId() != null) existing.setMaterialId(request.getMaterialId());
        if (request.getReqQty() != null) existing.setReqQty(request.getReqQty());
        if (request.getUomId() != null) existing.setUomId(request.getUomId());
        if (request.getPriorityId() != null) existing.setPriorityId(request.getPriorityId());
        if (request.getPrefRcvDate() != null) existing.setPrefRcvDate(request.getPrefRcvDate());
        if (request.getPrefManufactureId() != null) existing.setPrefManufactureId(request.getPrefManufactureId());
        if (request.getPrefCountryId() != null) existing.setPrefCountryId(request.getPrefCountryId());
        if (request.getAdditionalNote() != null) existing.setAdditionalNote(request.getAdditionalNote());
        if (request.getLastStatus() != null) existing.setLastStatus(request.getLastStatus());

        return toResponse(repoPort.save(existing));
    }

    @Override
    @Transactional(readOnly = true)
    public RequisitionResponse getById(Integer reqId) {

        log.info("Fetching Requisition with ID: {}", reqId);

        return toResponse(repoPort.findById(reqId)
                .orElseThrow(() -> new IllegalArgumentException("Requisition not found")));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RequisitionResponse> getAll(Pageable pageable, String searchTerm) {

        log.info("Fetching Requisition list | page: {} | size: {} | search: {}",
                pageable.getPageNumber(),
                pageable.getPageSize(),
                searchTerm);

        Page<RequisitionEntity> page =
                (searchTerm == null || searchTerm.isBlank())
                        ? repoPort.findAll(pageable)
                        : repoPort.search(searchTerm, pageable);

        return page.map(this::toResponse);
    }

    @Override
    @Transactional
    public void softDelete(Integer reqId) {

        log.info("Deleting Requisition with ID: {}", reqId);

        if (repoPort.findById(reqId).isEmpty()) {
            throw new IllegalArgumentException("Requisition not found");
        }
        repoPort.deleteById(reqId);

        log.info("Requisition deleted successfully with ID: {}", reqId);

    }

    private RequisitionResponse toResponse(RequisitionEntity entity) {

        RequisitionResponse response = new RequisitionResponse();
        response.setReqId(entity.getReqId());
        response.setReqNo(entity.getReqNo());
        response.setMaterialId(entity.getMaterialId());
        response.setReqQty(entity.getReqQty());
        response.setUomId(entity.getUomId());
        response.setPriorityId(entity.getPriorityId());
        response.setPrefRcvDate(entity.getPrefRcvDate());
        response.setPrefManufactureId(entity.getPrefManufactureId());
        response.setPrefCountryId(entity.getPrefCountryId());
        response.setAdditionalNote(entity.getAdditionalNote());
        response.setLastStatus(entity.getLastStatus());
        return response;
    }
}
