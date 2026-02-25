package com.wms.user.application.service;

import com.wms.commons.exception.ActionFailedException;
import com.wms.commons.exception.NotFoundException;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.department.DepartmentCreateRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.department.DepartmentUpdateRequest;
import com.wms.user.application.port.out.DepartmentRepositoryPort;
import com.wms.user.infrastructure.adapter.outbound.persistence.department.entity.DepartmentEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
public class DepartmentService {

    private final DepartmentRepositoryPort repo;

    public DepartmentService(DepartmentRepositoryPort repo) {
        this.repo = repo;
    }

    @Transactional
    public DepartmentEntity create(DepartmentCreateRequest req) throws RuntimeException{
        try {
            DepartmentEntity e = new DepartmentEntity();
            e.setDeptCode(req.getDeptCode());
            e.setDeptName(req.getDeptName());
            e.setCompanyId(req.getCompanyId());
            e.setAppId(req.getAppId());
            return repo.save(e);
        } catch (Exception e) {
            log.error("Department create: ", e);
            throw new RuntimeException("Department not created, reason: " + e.getMessage());
        }
    }

    @Transactional
    public DepartmentEntity updatePartial(Long id, DepartmentUpdateRequest req) throws RuntimeException {
        try {
            DepartmentEntity e = repo.findById(id).orElseThrow(() -> new NotFoundException("Department not found: " + id));
            if (req.getDeptCode() != null) e.setDeptCode(req.getDeptCode());
            if (req.getDeptName() != null) e.setDeptName(req.getDeptName());
            if (req.getCompanyId() != null) e.setCompanyId(req.getCompanyId());
            if (req.getAppId() != null) e.setAppId(req.getAppId());
            if (req.getDepartmentId() != null) e.setDeptId(req.getDepartmentId());
            return repo.save(e);
        } catch (RuntimeException e) {
            log.error("Department update: ", e);
            throw new RuntimeException("Department not updated, reason: " + e.getMessage());
        }
    }

    @Transactional(readOnly = true)
    public DepartmentEntity getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Department not found: " + id));
    }

    @Transactional(readOnly = true)
    public Page<DepartmentEntity> list(Pageable pageable) {
        return repo.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Page<DepartmentEntity> search(String q, Pageable pageable) {
        return repo.search(q, pageable);
    }

    @Transactional
    public void softDelete(Long id) {
        DepartmentEntity e = repo.findById(id).orElseThrow(() -> new NotFoundException("Department not found: " + id));
        try {
            repo.delete(e);
        } catch (Exception ex) {
            log.error("Department softDelete: ", ex);
            throw new ActionFailedException("Department delete failed");
        }

    }
}


