package com.demo.clinic.dto;

import jakarta.validation.constraints.NotBlank;
import java.time.Instant;
import java.time.LocalDate;

public class PatientDtos {
    public record PatientRequest(
            @NotBlank String firstName,
            @NotBlank String lastName,
            @NotBlank String mrn,
            LocalDate dateOfBirth,
            String gender,
            String phone,
            String email,
            String address) {}

    public record PatientResponse(
            Long id,
            String firstName,
            String lastName,
            String mrn,
            LocalDate dateOfBirth,
            String gender,
            String phone,
            String email,
            String address,
            Instant createdAt) {}
}
