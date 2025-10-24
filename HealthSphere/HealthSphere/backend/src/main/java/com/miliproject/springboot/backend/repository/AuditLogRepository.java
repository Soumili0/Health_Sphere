package com.miliproject.springboot.backend.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.miliproject.springboot.backend.model.AuditLog;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
    List<AuditLog> findByUserId(Long userId);
    List<AuditLog> findByTargetTableAndTargetId(String targetTable, Long targetId);
}