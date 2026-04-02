package com.demo.clinic.entity;

import jakarta.persistence.*;

@Entity
public class ClinicalNote extends BaseEntity {
    @ManyToOne(optional = false)
    private Patient patient;
    @ManyToOne
    private Visit visit;
    @Column(columnDefinition = "TEXT")
    private String note;

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    public Visit getVisit() { return visit; }
    public void setVisit(Visit visit) { this.visit = visit; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
}
