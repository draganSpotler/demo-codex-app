package com.demo.clinic.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Appointment extends BaseEntity {
    @ManyToOne(optional = false)
    private Patient patient;
    @Column(nullable = false)
    private LocalDateTime startTime;
    @Column(nullable = false)
    private String status;
    private String reason;

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
