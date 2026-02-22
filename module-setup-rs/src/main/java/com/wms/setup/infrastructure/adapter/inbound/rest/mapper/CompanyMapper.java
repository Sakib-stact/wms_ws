package com.wms.setup.infrastructure.adapter.inbound.rest.mapper;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.company.CompanyCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.company.CompanyResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.company.CompanyUpdateRequest;
import com.wms.setup.infrastructure.adapter.outbound.persistence.company.entity.CompanyEntity;

import java.util.Optional;

public final class CompanyMapper {

    private CompanyMapper() {}

    // CREATE → ENTITY
    public static CompanyEntity toEntity(CompanyCreateRequest request) {

        CompanyEntity entity = new CompanyEntity();

        entity.setCompanyCode(request.getCompanyCode());
        entity.setCompanyName(request.getCompanyName());
        entity.setEstdYear(request.getEstdYear());
        entity.setSlogan(request.getSlogan());
        entity.setAddress(request.getAddress());
        entity.setHeadOfficeAddress(request.getHeadOfficeAddress());
        entity.setIsMotherCompany(request.getIsMotherCompany());
        entity.setParentCompanyId(
                request.getParentCompanyId() != null ? request.getParentCompanyId() : 0L
        );
        entity.setCompanyLogo(request.getCompanyLogo());
        entity.setIsActive(1);

        return entity;
    }

    // ENTITY → RESPONSE
    public static CompanyResponse toResponse(CompanyEntity entity) {

        return CompanyResponse.builder()
                .companyId(entity.getCompanyId())
                .companyCode(entity.getCompanyCode())
                .companyName(entity.getCompanyName())
                .estdYear(entity.getEstdYear())
                .slogan(entity.getSlogan())
                .address(entity.getAddress())
                .headOfficeAddress(entity.getHeadOfficeAddress())
                .isMotherCompany(entity.getIsMotherCompany())
                .parentCompanyId(entity.getParentCompanyId())
                .companyLogo(entity.getCompanyLogo())
                .isActive(entity.getIsActive())
                .entryBy(entity.getEntryBy())
                .createdAt(entity.getCreatedAt())
                .updateBy(entity.getUpdateBy())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    // UPDATE → ENTITY
    public static void updateEntity(CompanyEntity entity, CompanyUpdateRequest request) {

        Optional.ofNullable(request.getCompanyName())
                .ifPresent(entity::setCompanyName);

        Optional.ofNullable(request.getEstdYear())
                .ifPresent(entity::setEstdYear);

        Optional.ofNullable(request.getSlogan())
                .ifPresent(entity::setSlogan);

        Optional.ofNullable(request.getAddress())
                .ifPresent(entity::setAddress);

        Optional.ofNullable(request.getHeadOfficeAddress())
                .ifPresent(entity::setHeadOfficeAddress);

        Optional.ofNullable(request.getIsMotherCompany())
                .ifPresent(entity::setIsMotherCompany);

        Optional.ofNullable(request.getParentCompanyId())
                .ifPresent(entity::setParentCompanyId);

        Optional.ofNullable(request.getCompanyLogo())
                .ifPresent(entity::setCompanyLogo);

        Optional.ofNullable(request.getIsActive())
                .ifPresent(entity::setIsActive);
    }

}
