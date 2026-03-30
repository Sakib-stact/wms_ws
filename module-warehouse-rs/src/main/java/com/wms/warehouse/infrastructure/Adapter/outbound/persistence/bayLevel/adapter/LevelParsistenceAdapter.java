package com.wms.warehouse.infrastructure.adapter.outbound.persistence.bayLevel.adapter;

import com.wms.warehouse.domain.model.Bay;
import com.wms.warehouse.domain.model.Level;
import com.wms.warehouse.domain.port.outbound.BayRepoPort;
import com.wms.warehouse.domain.port.outbound.LevelRepoPort;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.mapper.LevelMapper;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bay.entitys.BayEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bayLevel.entitys.LevelEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bayLevel.repo.LevelJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class LevelParsistenceAdapter implements LevelRepoPort {
    private final LevelJpaRepo levelJpaRepo;
    private final BayRepoPort bayRepoPort;
    private final LevelMapper levelMapper;

    @Override
    public List<Level> saveAll(List<Level> level) {
        System.out.println("BayId : "+level.get(0).getBayId());
        BayEntity bay=bayRepoPort.findBay(level.get(0).getBayId());

//        List<LevelEntity> levelEntitiess = level.stream()
//                .map(levelMapper::toEntity)  // call MapStruct mapper for each item
//                .collect(Collectors.toList());

        List<LevelEntity> levelEntities = level.stream()
                .map(levelMapper::toEntity)
                .peek(l -> l.setBay(bay))   // set bay for every level
                .collect(Collectors.toList());

         levelJpaRepo.saveAll(levelEntities);
        List<Level> savedLevels = levelEntities.stream()
                .map(levelMapper::toDomain)
                .collect(Collectors.toList());
        return savedLevels;
    }

    @Override
    public void deleteByBay(Long bay_id) {
        BayEntity bay=bayRepoPort.findBay(bay_id);
        System.out.println("bay____ : "+bay.getId());
        List<LevelEntity> levels=levelJpaRepo.findByBayId(bay_id);
        for(LevelEntity level : levels){
            System.out.println("levelId : "+level.getLevelId());
            levelJpaRepo.delete(level);
        }
//        levelJpaRepo.deleteByBay(bay);
    }

    @Override
    public void update(Bay bay, int levelQty) {
//        BayEntity bay=bayRepoPort.findBay(id);
//        System.out.println("bay____ : "+bay.getId());
        int counter=1;
        List<LevelEntity> levels=levelJpaRepo.findByBayId(bay.getId());
        List<LevelEntity> active = levels.stream()
                .filter(l -> l.getIsActive() == 1)
                .toList();
        counter=active.size();
        List<LevelEntity> inactive = levels.stream()
                .filter(l -> l.getIsActive() == 0)
                .toList();
        long needed = levelQty - active.size();

        if(needed >= 0) {
            for (LevelEntity level : inactive) {
                if (needed <= 0) break;
                System.out.println("levelId : " + level.getLevelId());
                level.setIsActive(1);
                levelJpaRepo.save(level);
                counter++;
                needed--;
            }
            List<Level> lev = new ArrayList<>();
            while (needed > 0) {
                Level level = new Level();
                level.setLevelName("Level-" + counter);
                level.setIsActive(1);
                level.setLevelCode(bay.getBayCode() + "-BL" + counter);
                System.out.println("setup byID : " + bay.getId() + " levelCode : " + bay.getBayCode() + "-level" + counter);
                level.setBayId(bay.getId());  // associate with bay
                lev.add(level);
                needed--;
                counter++;
            }
            if (!lev.isEmpty()) {
                saveAll(lev);
            }
        }else if(needed < 0){
            long toDelete = active.size() - levelQty;
            List<LevelEntity> levelsToDelete = levels.subList(active.size() - (int) toDelete, active.size());
            for (LevelEntity level : levelsToDelete) {
                // Delete child levels first
                levelJpaRepo.delete(level);
            }
        }

    }
}
