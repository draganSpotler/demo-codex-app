package com.demo.clinic.entity;

import jakarta.persistence.*;

@Entity
public class Diagnosis extends BaseEntity {
    @ManyToOne(optional = false)
    private Patient patient;
    @ManyToOne
    private Visit visit;
    @Column(nullable = false)
    private String code;
    @Column(nullable = false)
    private String description;

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    public Visit getVisit() { return visit; }
    public void setVisit(Visit visit) { this.visit = visit; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
