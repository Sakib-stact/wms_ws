package com.wms.user.infrastructure.adapter.outbound.persistence.user.repo;

import com.wms.user.infrastructure.adapter.outbound.persistence.user.entity.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByUserName(String userName);

    Optional<UserEntity> findByEmail(String email);

    Optional<UserEntity> findByUserCode(String userCode);

    boolean existsByUserName(String userName);

    boolean existsByEmail(String email);

    boolean existsByUserCode(String userCode);

    @Query("SELECT u FROM UserEntity u WHERE " +
            "LOWER(u.userName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(u.userFullName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(u.email) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(u.userCode) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    Page<UserEntity> searchUsers(@Param("searchTerm") String searchTerm, Pageable pageable);
}
