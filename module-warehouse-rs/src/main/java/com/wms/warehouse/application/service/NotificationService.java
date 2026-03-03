package com.wms.warehouse.application.service;

import com.wms.warehouse.application.port.in.NotificationUseCase;
import com.wms.warehouse.application.port.out.NotificationRepoPort;
import com.wms.warehouse.application.port.out.RequisitionRepoPort;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.notification.*;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.notification.entity.NotificationEntity;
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
public class NotificationService implements NotificationUseCase {

    private final NotificationRepoPort repoPort;
    private final RequisitionRepoPort requisitionRepo;

    @Override
    @Transactional
    public NotificationResponse create(NotificationCreateRequest request) {

        NotificationEntity entity = new NotificationEntity();

        RequisitionEntity requisition = requisitionRepo.findById(
                Math.toIntExact(request.getReqId())
        ).orElseThrow(() -> new IllegalArgumentException("Requisition not found"));

        entity.setRequisition(requisition);
        entity.setSupplierId(request.getSupplierId());
        entity.setManufactureId(request.getManufactureId());
        entity.setCountryOriginId(request.getCountryOriginId());

        entity.setOrderQty(request.getOrderQty());
        entity.setOrderDate(request.getOrderDate());
        entity.setExpectedDeliveryDate(request.getExpectedDeliveryDate());
        entity.setTransportType(request.getTransportType());
        entity.setNotificationNote(request.getNotificationNote());
        entity.setOrderNo(request.getOrderNo());
        entity.setInvoiceNo(request.getInvoiceNo());

        entity.setConsigneeBank(request.getConsigneeBank());
        entity.setBankAddress(request.getBankAddress());
        entity.setLcNo(request.getLcNo());

        entity.setTotalContainer(request.getTotalContainer());
        entity.setNetWtPerContainer(request.getNetWtPerContainer());
        entity.setGrossWtPerContainer(request.getGrossWtPerContainer());
        entity.setTotalWeight(request.getTotalWeight());

        entity.setInvoicePrice(request.getInvoicePrice());
        entity.setFobPrice(request.getFobPrice());
        entity.setFreightCharge(request.getFreightCharge());
        entity.setFinalPrice(request.getFinalPrice());

        entity.setPortOfLoading(request.getPortOfLoading());
        entity.setPortOfDischarge(request.getPortOfDischarge());
        entity.setBatchNo(request.getBatchNo());
        entity.setManufacturingDate(request.getManufacturingDate());
        entity.setExpiryDate(request.getExpiryDate());
        entity.setFlightNo(request.getFlightNo());

        return toResponse(repoPort.save(entity));
    }

    @Override
    @Transactional
    public NotificationResponse update(Long id, NotificationUpdateRequest request) {

        NotificationEntity entity = repoPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Notification not found"));

        if (request.getSupplierId() != null) entity.setSupplierId(request.getSupplierId());
        if (request.getManufactureId() != null) entity.setManufactureId(request.getManufactureId());
        if (request.getCountryOriginId() != null) entity.setCountryOriginId(request.getCountryOriginId());

        if (request.getOrderQty() != null) entity.setOrderQty(request.getOrderQty());
        if (request.getOrderDate() != null) entity.setOrderDate(request.getOrderDate());
        if (request.getExpectedDeliveryDate() != null) entity.setExpectedDeliveryDate(request.getExpectedDeliveryDate());
        if (request.getTransportType() != null) entity.setTransportType(request.getTransportType());
        if (request.getNotificationNote() != null) entity.setNotificationNote(request.getNotificationNote());
        if (request.getOrderNo() != null) entity.setOrderNo(request.getOrderNo());
        if (request.getInvoiceNo() != null) entity.setInvoiceNo(request.getInvoiceNo());

        if (request.getConsigneeBank() != null) entity.setConsigneeBank(request.getConsigneeBank());
        if (request.getBankAddress() != null) entity.setBankAddress(request.getBankAddress());
        if (request.getLcNo() != null) entity.setLcNo(request.getLcNo());

        if (request.getTotalContainer() != null) entity.setTotalContainer(request.getTotalContainer());
        if (request.getNetWtPerContainer() != null) entity.setNetWtPerContainer(request.getNetWtPerContainer());
        if (request.getGrossWtPerContainer() != null) entity.setGrossWtPerContainer(request.getGrossWtPerContainer());
        if (request.getTotalWeight() != null) entity.setTotalWeight(request.getTotalWeight());

        if (request.getInvoicePrice() != null) entity.setInvoicePrice(request.getInvoicePrice());
        if (request.getFobPrice() != null) entity.setFobPrice(request.getFobPrice());
        if (request.getFreightCharge() != null) entity.setFreightCharge(request.getFreightCharge());
        if (request.getFinalPrice() != null) entity.setFinalPrice(request.getFinalPrice());

        if (request.getPortOfLoading() != null) entity.setPortOfLoading(request.getPortOfLoading());
        if (request.getPortOfDischarge() != null) entity.setPortOfDischarge(request.getPortOfDischarge());
        if (request.getBatchNo() != null) entity.setBatchNo(request.getBatchNo());
        if (request.getManufacturingDate() != null) entity.setManufacturingDate(request.getManufacturingDate());
        if (request.getExpiryDate() != null) entity.setExpiryDate(request.getExpiryDate());
        if (request.getFlightNo() != null) entity.setFlightNo(request.getFlightNo());

        return toResponse(repoPort.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public NotificationResponse getById(Long id) {

        log.info("Fetching Notification ID: {}", id);

        return repoPort.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("Notification not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<NotificationResponse> getAll(Pageable pageable, String searchTerm) {

        log.info("Fetching all Notifications with page: {}, size: {}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        Page<NotificationEntity> page =
                (searchTerm == null || searchTerm.isBlank())
                        ? repoPort.findAll(pageable)
                        : repoPort.search(searchTerm, pageable);

        return page.map(this::toResponse);
    }

    @Override
    @Transactional
    public void softDelete(Long id) {

        log.info("Deleting Notification ID: {}", id);

        repoPort.deleteById(id);
    }

    private NotificationResponse toResponse(NotificationEntity entity) {

        NotificationResponse r = new NotificationResponse();

        r.setNotificationId(entity.getNotificationId());
        r.setReqId(entity.getRequisition().getReqId());
        r.setSupplierId(entity.getSupplierId());
        r.setManufactureId(entity.getManufactureId());
        r.setCountryOriginId(entity.getCountryOriginId());

        r.setOrderQty(entity.getOrderQty());
        r.setOrderDate(entity.getOrderDate());
        r.setExpectedDeliveryDate(entity.getExpectedDeliveryDate());
        r.setTransportType(entity.getTransportType());
        r.setNotificationNote(entity.getNotificationNote());
        r.setOrderNo(entity.getOrderNo());
        r.setInvoiceNo(entity.getInvoiceNo());

        r.setConsigneeBank(entity.getConsigneeBank());
        r.setBankAddress(entity.getBankAddress());
        r.setLcNo(entity.getLcNo());

        r.setTotalContainer(entity.getTotalContainer());
        r.setNetWtPerContainer(entity.getNetWtPerContainer());
        r.setGrossWtPerContainer(entity.getGrossWtPerContainer());
        r.setTotalWeight(entity.getTotalWeight());

        r.setInvoicePrice(entity.getInvoicePrice());
        r.setFobPrice(entity.getFobPrice());
        r.setFreightCharge(entity.getFreightCharge());
        r.setFinalPrice(entity.getFinalPrice());

        r.setPortOfLoading(entity.getPortOfLoading());
        r.setPortOfDischarge(entity.getPortOfDischarge());
        r.setBatchNo(entity.getBatchNo());
        r.setManufacturingDate(entity.getManufacturingDate());
        r.setExpiryDate(entity.getExpiryDate());
        r.setFlightNo(entity.getFlightNo());

        return r;
    }
}