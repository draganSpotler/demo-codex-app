package com.demo.clinic.repository;

import com.demo.clinic.entity.Medication;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicationRepository extends JpaRepository<Medication, Long> {
    List<Medication> findByPatientIdOrderByCreatedAtDesc(Long patientId);
}
