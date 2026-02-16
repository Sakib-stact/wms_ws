package com.wms.user.application.port.out;

import com.wms.user.infrastructure.adapter.outbound.persistence.user.entity.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface UserRepositoryPort {

    UserEntity save(UserEntity entity);

    Optional<UserEntity> findById(Long id);

    Optional<UserEntity> findByUserName(String userName);

    Optional<UserEntity> findByEmail(String email);

    Optional<UserEntity> findByUserCode(String userCode);

    boolean existsByUserName(String userName);

    boolean existsByEmail(String email);

    boolean existsByUserCode(String userCode);

    Page<UserEntity> findAll(Pageable pageable);

    Page<UserEntity> search(String searchTerm, Pageable pageable);

    void delete(UserEntity entity);

    void deleteById(Long id);

    boolean existsById(Long id);
}