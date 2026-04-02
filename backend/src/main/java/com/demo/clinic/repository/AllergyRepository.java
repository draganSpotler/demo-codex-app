package com.demo.clinic.repository;

import com.demo.clinic.entity.Allergy;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AllergyRepository extends JpaRepository<Allergy, Long> {
    List<Allergy> findByPatientIdOrderByCreatedAtDesc(Long patientId);
}
