package com.demo.clinic.repository;

import com.demo.clinic.entity.Vital;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VitalRepository extends JpaRepository<Vital, Long> {
    List<Vital> findByPatientIdOrderByCreatedAtDesc(Long patientId);
}
