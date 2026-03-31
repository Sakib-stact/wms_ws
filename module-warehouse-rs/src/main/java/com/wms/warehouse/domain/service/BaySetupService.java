package com.wms.warehouse.domain.service;

import com.wms.commons.exception.NotFoundException;
import com.wms.warehouse.domain.model.Bay;
import com.wms.warehouse.domain.model.Level;
import com.wms.warehouse.domain.port.inbound.BayUseCase;
import com.wms.warehouse.domain.port.outbound.BayRepoPort;
import com.wms.warehouse.domain.port.outbound.LevelRepoPort;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay.BayCreateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay.BayItem;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay.BayResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.mapper.BayMapper;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bay.entitys.BayEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bay.repo.BayJpaRepo;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bayLevel.adapter.LevelParsistenceAdapter;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bayLevel.entitys.LevelEntity;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class BaySetupService implements BayUseCase {
    private final BayRepoPort bayRepoPort;
    private final LevelRepoPort levelRepoPort;
    private final BayMapper bayMapper;
    private final BayJpaRepo bayJpaRepo;

    @Override
    public List<BayResponse> create(List<BayItem> request) {

        List<BayEntity> existingBays = new ArrayList<>();
        for (BayItem item : request) {
            existingBays = bayRepoPort.findByRowIdOrderByIdAsc(item.getRowId());

//            existingBays.stream()
//                    .map(BayEntity::getId) // or any getter
//                    .forEach(System.out::println);
//            System.out.println("getBayQuantity:   "+item.getRowId());
            List<BayEntity> activeBays = existingBays.stream()
                    .filter(b -> b.getIsActive() == 1)
                    .toList();

            List<BayEntity> inactiveBays = existingBays.stream()
                    .filter(b -> b.getIsActive() == 0)
                    .toList();

            System.out.println("active : "+activeBays.size());
            long needed = item.getBayQuantity() - activeBays.size();
            if(existingBays.isEmpty() || needed > 0) {
                char c='A';
                c = (char) (c + existingBays.size());
                for (BayEntity bay : inactiveBays) {
                    if (needed <= 0) break;
                    bay.setIsActive(1);
                    bayJpaRepo.save(bay);
//                    bayRepoPort.save(bayMapper.toDomain(bay));
                    levelRepoPort.update(bayMapper.toDomain(bay),Integer.parseInt(String.valueOf(item.getLevelQtyPerBay())));
                    needed--;
                }
                while (needed > 0) {
                    Bay bay = new Bay();
                    bay.setRowId(item.getRowId());
//                bay.setBayCode("BAY-" + item.getRowId() + "-" + i);   // example code
                    bay.setBayCode(bayRepoPort.getRowCode(item.getRowId()) + "-B" + c);
                    System.out.println("rowCode : " + bayRepoPort.getRowCode(item.getRowId()));
                    bay.setBayName("Bay" + c);
                    bay.setBayHeightInMeter(0); // default or configurable
                    bay.setByWidthInMeter(0);  // default or configurable
                    // Save bay first to get generated ID
                    Bay savedBay = bayRepoPort.save(bay);
                    System.out.println(savedBay.getId());
                    levelRepoPort.update(savedBay,Integer.parseInt(String.valueOf(item.getLevelQtyPerBay())));
                    c++;
                    needed--;
                    existingBays.add(bayMapper.toEntity(bay));
                }

//                for (int i = 1; i <= needed; i++) {
//                    Bay bay = new Bay();
//                    bay.setRowId(item.getRowId());
////                bay.setBayCode("BAY-" + item.getRowId() + "-" + i);   // example code
//                    bay.setBayCode(bayRepoPort.getRowCode(item.getRowId()) + "-B" + c);
//                    System.out.println("rowCode : " + bayRepoPort.getRowCode(item.getRowId()));
//                    bay.setBayName("Bay" + c);
//                    bay.setBayHeightInMeter(5.0); // default or configurable
//                    bay.setByWidthInMeter(3.0);  // default or configurable
//                    // Save bay first to get generated ID
//                    Bay savedBay = bayRepoPort.save(bay);
//                    c++;
//
//                    // Create levels for this bay
//                    List<Level> levels = new ArrayList<>();
//                    for (int j = 1; j <= item.getLevelQtyPerBay(); j++) {
//                        Level level = new Level();
//                        level.setLevelName("Level-" + j);
//                        level.setIsActive(1);
//                        level.setLevelCode(savedBay.getBayCode() + "-BL" + j);
//                        System.out.println("setup byID : " + savedBay.getId() + " levelCode : " + savedBay.getBayCode() + "-level" + j);
//                        level.setBayId(savedBay.getId());  // associate with bay
//                        levels.add(level);
//                    }
//                    levelRepoPort.saveAll(levels);
//                    createdBays.add(bayMapper.toEntity(savedBay));
//                }
            }else if (needed < 0) {
                // 3️⃣ Delete excess bays from last
                long toDelete = activeBays.size() - item.getBayQuantity();
                List<BayEntity> baysToDelete = existingBays.subList(activeBays.size() - (int) toDelete, activeBays.size());

                for (BayEntity bay : baysToDelete) {
                    // Delete child levels first
                    levelRepoPort.deleteByBay(bay.getId());
                    // Then delete bay
                    bayRepoPort.delete(bay);
//                    existingBays.remove(bay);
                }
            }else
            {
                for(BayEntity bay: existingBays){
                    levelRepoPort.update(bayMapper.toDomain(bay),Integer.parseInt(String.valueOf(item.getLevelQtyPerBay())));
                }
            }

        }


        // Map to response
        return existingBays.stream()
                .map(bayMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Bay update(Long rowId, Bay request) {
        return null;
    }

    @Override
    public BayResponse getById(Long bayId) {
        BayEntity bay = bayJpaRepo.findById(bayId)
                .orElseThrow(() -> new NotFoundException("Bay not found with ID: " + bayId));
        return bayMapper.toResponse(bay);
    }

    @Override
    public Page<BayResponse> getAllByRowId(Long rowId, Pageable pageable) {
        return bayJpaRepo.findAllByRowId(rowId, pageable).map(bayMapper::toResponse);
    }

    @Override
    public Page<BayResponse> getAll(Pageable pageable) {
        return bayJpaRepo.findAll(pageable).map(bayMapper::toResponse);
    }

//    @Override
//    @org.springframework.transaction.annotation.Transactional(readOnly = true)
//    public Page<ZoneResponse> getAll(Pageable pageable) {
//        return zoneRepoPort.findAll(pageable).map(zoneMapper::toResponse);
//    }
}
