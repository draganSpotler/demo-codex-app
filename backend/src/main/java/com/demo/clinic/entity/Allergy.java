package com.demo.clinic.entity;

import jakarta.persistence.*;

@Entity
public class Allergy extends BaseEntity {
    @ManyToOne(optional = false)
    private Patient patient;
    @Column(nullable = false)
    private String allergen;
    private String reaction;

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    public String getAllergen() { return allergen; }
    public void setAllergen(String allergen) { this.allergen = allergen; }
    public String getReaction() { return reaction; }
    public void setReaction(String reaction) { this.reaction = reaction; }
}
