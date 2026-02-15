package com.wms.user.infrastructure.adapter.outbound.persistence.user.repo;

import com.wms.user.infrastructure.adapter.outbound.persistence.user.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
}
