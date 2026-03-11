package com.wms.setup.application.port.in;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.Zone.ZoneCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.Zone.ZoneResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.Zone.ZoneUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ZoneUseCase {

    List<ZoneResponse> create(ZoneCreateRequest request);

    ZoneResponse update(Long zoneId, ZoneUpdateRequest request);

    ZoneResponse getById(Long zoneId);

    Page<ZoneResponse> getAll(Pageable pageable);

    Page<ZoneResponse> getAllByRoomId(Long roomId, Pageable pageable);

    void softDelete(Long zoneId);
}
