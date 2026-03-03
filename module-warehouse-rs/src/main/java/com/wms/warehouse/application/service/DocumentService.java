package com.wms.warehouse.application.service;

//import com.wms.setup.application.port.out.DocTypeRepoPort;
//import com.wms.setup.infrastructure.adapter.outbound.persistence.doctype.entity.DocTypeEntity;
import com.wms.warehouse.application.port.in.DocumentUseCase;
import com.wms.warehouse.application.port.out.DocumentRepoPort;
import com.wms.warehouse.application.port.out.NotificationRepoPort;
import com.wms.warehouse.application.port.out.RequisitionRepoPort;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.document.DocumentCreateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.document.DocumentResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.document.DocumentUpdateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.notification.*;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.documents.entity.DocumentEntity;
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
public class DocumentService implements DocumentUseCase {

    private final DocumentRepoPort repoPort;
    private final NotificationRepoPort notificationRepo;
    private final RequisitionRepoPort requisitionRepo;
//    private final DocTypeRepoPort docTypeRepo;

    @Override
    @Transactional
    public DocumentResponse create(DocumentCreateRequest request) {

        log.info("Creating Document...");

        DocumentEntity entity = new DocumentEntity();

        // Validate Notification
        NotificationEntity notification =
                notificationRepo.findById(request.getNotificationId())
                        .orElseThrow(() -> new IllegalArgumentException("Notification not found"));

        // Validate Requisition
        Integer requisitionId = Math.toIntExact(request.getReqId());

        RequisitionEntity requisition = requisitionRepo.findById(requisitionId)
                .orElseThrow(() -> new IllegalArgumentException("Requisition not found"));

        // Set relations (since these are still ManyToOne inside same module)
        entity.setNotification(notification);
        entity.setRequisition(requisition);

        // Direct FK set (NO fetching DocType)
        entity.setDocTypeId(request.getDocTypeId());

        entity.setMimeType(request.getMimeType());

        DocumentEntity saved = repoPort.save(entity);

        return toResponse(saved);
    }

    @Override
    @Transactional
    public DocumentResponse update(Integer docId, DocumentUpdateRequest request) {

        DocumentEntity existing = repoPort.findById(docId)
                .orElseThrow(() -> new IllegalArgumentException("Document not found"));

        // Notification relation
        if (request.getNotificationId() != null) {

            NotificationEntity notification =
                    notificationRepo.findById(request.getNotificationId())
                            .orElseThrow(() -> new IllegalArgumentException("Notification not found"));

            existing.setNotification(notification);
        }

        // Requisition relation
        if (request.getReqId() != null) {

            Integer requisitionId = Math.toIntExact(request.getReqId());

            RequisitionEntity requisition = requisitionRepo.findById(requisitionId)
                    .orElseThrow(() -> new IllegalArgumentException("Requisition not found"));

            existing.setRequisition(requisition);
        }

        // DocType FK only (NO ENTITY FETCH)
        if (request.getDocTypeId() != null) {
            existing.setDocTypeId(request.getDocTypeId());
        }

        // Normal column
        if (request.getMimeType() != null) {
            existing.setMimeType(request.getMimeType());
        }

        return toResponse(repoPort.save(existing));
    }

    @Override
    @Transactional(readOnly = true)
    public DocumentResponse getById(Integer docId) {

        return repoPort.findById(docId)
                .map(this::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("Document not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DocumentResponse> getAll(Pageable pageable, String searchTerm) {

        Page<DocumentEntity> page =
                (searchTerm == null || searchTerm.isBlank())
                        ? repoPort.findAll(pageable)
                        : repoPort.search(searchTerm, pageable);

        return page.map(this::toResponse);
    }

    @Override
    @Transactional
    public void softDelete(Integer docId) {

        repoPort.deleteById(docId);
    }

    private DocumentResponse toResponse(DocumentEntity entity) {

        DocumentResponse response = new DocumentResponse();
        response.setDocId(entity.getDocId());
        response.setNotificationId(
                entity.getNotification() != null
                        ? entity.getNotification().getNotificationId()
                        : null
        );

        response.setReqId(
                entity.getRequisition() != null
                        ? entity.getRequisition().getReqId()
                        : null
        );

        response.setDocTypeId(entity.getDocTypeId());

        response.setMimeType(entity.getMimeType());
        return response;
    }
}
