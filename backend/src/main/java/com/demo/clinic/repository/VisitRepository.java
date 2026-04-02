package com.demo.clinic.repository;

import com.demo.clinic.entity.Visit;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VisitRepository extends JpaRepository<Visit, Long> {
    List<Visit> findByPatientIdOrderByVisitTimeDesc(Long patientId);
}
