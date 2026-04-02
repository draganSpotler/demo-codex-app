package com.demo.clinic.entity;

import jakarta.persistence.*;

@Entity
public class Vital extends BaseEntity {
    @ManyToOne(optional = false)
    private Patient patient;
    @ManyToOne
    private Visit visit;
    @Column(nullable = false)
    private String type;
    @Column(nullable = false)
    private String value;

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    public Visit getVisit() { return visit; }
    public void setVisit(Visit visit) { this.visit = visit; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
}
