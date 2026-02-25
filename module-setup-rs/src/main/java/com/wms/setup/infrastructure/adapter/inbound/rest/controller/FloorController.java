package com.wms.setup.infrastructure.adapter.inbound.rest.controller;

import com.wms.setup.application.port.in.BuildingUseCase;
import com.wms.setup.application.port.in.FloorUseCase;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorCreateRequest;
import com.wms.setup.infrastructure.adapter.outbound.persistence.floor.entity.FloorEntity;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@Tag(name = "Floor", description = "Floor management APIs")
@RestController
@RequestMapping("/api/v1/floor")
@Slf4j
public class FloorController {

    private final FloorUseCase useCase;
    public FloorController(FloorUseCase useCase) {
        this.useCase = useCase;
    }


    @PostMapping
    public ResponseEntity createFloor(@RequestBody FloorCreateRequest floor){
        useCase.createFloor(floor);
        return ResponseEntity.ok().body("Saved Floor");
    }

}
