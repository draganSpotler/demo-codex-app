package com.demo.clinic.entity;

import jakarta.persistence.*;

@Entity
public class Medication extends BaseEntity {
    @ManyToOne(optional = false)
    private Patient patient;
    @Column(nullable = false)
    private String name;
    private String dosage;
    private String frequency;

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDosage() { return dosage; }
    public void setDosage(String dosage) { this.dosage = dosage; }
    public String getFrequency() { return frequency; }
    public void setFrequency(String frequency) { this.frequency = frequency; }
}
