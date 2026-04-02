package com.demo.clinic.repository;

import com.demo.clinic.entity.Appointment;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findTop10ByStartTimeAfterOrderByStartTimeAsc(LocalDateTime dateTime);
}
