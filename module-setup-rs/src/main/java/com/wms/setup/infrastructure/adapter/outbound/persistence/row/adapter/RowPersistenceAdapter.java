package com.wms.setup.infrastructure.adapter.outbound.persistence.row.adapter;

import com.wms.setup.application.port.out.RowRepoPort;
import com.wms.setup.infrastructure.adapter.outbound.persistence.row.entity.RowEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.row.repo.RowJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RowPersistenceAdapter implements RowRepoPort {

    private  final RowJpaRepository rowJpaRepo;

    @Override
    public RowEntity save(RowEntity row) {
        return rowJpaRepo.save(row);
    }

    @Override
    public List<RowEntity> saveAll(List<RowEntity> rows) {
        return rowJpaRepo.saveAll(rows);
    }

    @Override
    public Optional<RowEntity> findById(Long rowId) {
        return rowJpaRepo.findById(rowId);
    }

    @Override
    public Page<RowEntity> findAll(Pageable pageable) {
        return rowJpaRepo.findAll(pageable);
    }

    @Override
    public RowEntity findByZone_ZoneIdAndRowName(Long zoneId, String rowName) {
        return rowJpaRepo.findByZone_ZoneIdAndRowName(zoneId, rowName);
    }

    @Override
    public Page<RowEntity> findAllByZone_ZoneId(Long zoneId, Pageable pageable) {
        return rowJpaRepo.findAllByZone_ZoneId(zoneId, pageable);
    }

    @Override
    public boolean existsByRowCode(String rowCode) {
        return rowJpaRepo.existsByRowCode(rowCode);
    }

    @Override
    public void deleteById(Long rowId) {
        rowJpaRepo.deleteById(rowId);
    }

}
