package com.wms.setup.infrastructure.adapter.inbound.rest.mapper;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.app.AppCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.app.AppResponse;
import com.wms.setup.infrastructure.adapter.outbound.persistence.app.entity.AppEntity;

public class BuildingMapper {

    public static AppEntity app(AppCreateRequest request){
        AppEntity app = AppEntity.builder()
                .appCode(request.getAppCode())
                .appLabel(request.getAppLabel())
                .appType(request.getAppType())
                .targetedPlatform(request.getTargetedPlatform())
                .versionCode(request.getVersionCode())
                .versionSlNo(request.getVersionSlNo())
                .lastUpdateType(request.getLastUpdateType())
                .build();
        return app;
    }

    public static AppResponse toResponse(AppEntity app) {
        return AppResponse.builder()
                .appId(app.getAppId())
                .appCode(app.getAppCode())
                .appLabel(app.getAppLabel())
                .appType(app.getAppType())
                .targetedPlatform(app.getTargetedPlatform())
                .versionCode(app.getVersionCode())
                .versionSlNo(app.getVersionSlNo())
                .lastUpdateType(app.getLastUpdateType())
                .build();
    }


}
