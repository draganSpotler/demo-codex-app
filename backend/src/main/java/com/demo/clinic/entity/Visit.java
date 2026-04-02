package com.demo.clinic.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Visit extends BaseEntity {
    @ManyToOne(optional = false)
    private Patient patient;
    @ManyToOne
    private Appointment appointment;
    @Column(nullable = false)
    private LocalDateTime visitTime;
    private String chiefComplaint;

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    public Appointment getAppointment() { return appointment; }
    public void setAppointment(Appointment appointment) { this.appointment = appointment; }
    public LocalDateTime getVisitTime() { return visitTime; }
    public void setVisitTime(LocalDateTime visitTime) { this.visitTime = visitTime; }
    public String getChiefComplaint() { return chiefComplaint; }
    public void setChiefComplaint(String chiefComplaint) { this.chiefComplaint = chiefComplaint; }
}
