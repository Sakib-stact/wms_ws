package com.wms.auth.repo;

import com.wms.auth.entity.ScUsers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface UserRepo extends JpaRepository<ScUsers, Long> {
    Optional<ScUsers> findByUserName(String username);

    @Query(value = "SELECT 'Admin' roleName", nativeQuery = true)
    List<String> getUserRoles(Long userId);

    @Query(value = " SELECT '1234' COMPANY_NO ", nativeQuery = true)
    Optional<String> getCompanyNo(@Param("COMPANY_ID") Integer companyId);

}
