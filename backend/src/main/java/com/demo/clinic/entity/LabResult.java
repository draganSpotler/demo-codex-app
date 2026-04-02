package com.demo.clinic.entity;

import jakarta.persistence.*;

@Entity
public class LabResult extends BaseEntity {
    @ManyToOne(optional = false)
    private Patient patient;
    private String testName;
    private String resultValue;
    private String unit;

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    public String getTestName() { return testName; }
    public void setTestName(String testName) { this.testName = testName; }
    public String getResultValue() { return resultValue; }
    public void setResultValue(String resultValue) { this.resultValue = resultValue; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
}
