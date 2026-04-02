package com.demo.clinic.repository;

import com.demo.clinic.entity.AuditLog;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
    List<AuditLog> findByPatientIdOrderByCreatedAtDesc(Long patientId);
}
