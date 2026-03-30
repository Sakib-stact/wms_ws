package com.wms.warehouse.domain.port.outbound;

import com.wms.warehouse.domain.model.Bay;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bay.entitys.BayEntity;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Repository;

import java.util.List;


public interface BayRepoPort {
    Bay save(Bay bay);

    BayEntity findBay(long bayId);

    String getRowCode(long rowId);

    List<BayEntity> findByRowIdOrderByIdAsc(@NotNull(message = "rowId cannot be null") Long rowId);

    void delete(BayEntity bay);
}
