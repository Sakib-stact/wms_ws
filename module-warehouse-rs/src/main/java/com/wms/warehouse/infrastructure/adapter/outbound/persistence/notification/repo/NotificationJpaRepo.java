package com.wms.warehouse.infrastructure.adapter.outbound.persistence.notification.repo;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.notification.entity.NotificationEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface NotificationJpaRepo extends JpaRepository<NotificationEntity, Long> {

    @Query("""
        SELECT n FROM NotificationEntity n
        WHERE CAST(n.reqId as string) LIKE CONCAT('%', :searchTerm, '%')
        OR n.orderNo LIKE LOWER(CONCAT('%', :searchTerm, '%'))
    """)
    Page<NotificationEntity> search(@Param("searchTerm") String searchTerm, Pageable pageable);
}