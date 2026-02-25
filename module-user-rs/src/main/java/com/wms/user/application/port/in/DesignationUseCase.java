package com.wms.user.application.port.in;

import com.wms.user.infrastructure.adapter.inbound.rest.dto.designation.DesignationCreateRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.designation.DesignationUpdateRequest;
import com.wms.user.infrastructure.adapter.outbound.persistence.designation.entity.DesignationEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DesignationUseCase {

    DesignationEntity create(DesignationCreateRequest request);

    DesignationEntity updatePartial(Long designationId, DesignationUpdateRequest request);

    DesignationEntity getById(Long designationId);

    DesignationEntity getByDesigCode(String desigCode);

    Page<DesignationEntity> list(Pageable pageable);

    Page<DesignationEntity> search(String searchTerm, Pageable pageable);

    void softDelete(Long designationId);

    void hardDelete(Long designationId);
}