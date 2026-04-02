package com.demo.clinic.repository;

import com.demo.clinic.entity.LabResult;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LabResultRepository extends JpaRepository<LabResult, Long> {
    List<LabResult> findByPatientIdOrderByCreatedAtDesc(Long patientId);
}
