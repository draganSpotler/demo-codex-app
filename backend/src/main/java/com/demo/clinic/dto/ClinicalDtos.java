package com.demo.clinic.dto;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

public class ClinicalDtos {
    public record AppointmentRequest(Long patientId, LocalDateTime startTime, String status, String reason) {}
    public record AppointmentResponse(Long id, Long patientId, LocalDateTime startTime, String status, String reason) {}
    public record VisitRequest(Long patientId, Long appointmentId, LocalDateTime visitTime, String chiefComplaint) {}
    public record VisitResponse(Long id, Long patientId, LocalDateTime visitTime, String chiefComplaint) {}

    public record TimelineEntry(String type, String summary, Instant createdAt) {}
    public record TimelineResponse(Long patientId, List<TimelineEntry> entries) {}

    public record DiagnosisRequest(Long patientId, Long visitId, String code, String description) {}
    public record MedicationRequest(Long patientId, String name, String dosage, String frequency) {}
    public record AllergyRequest(Long patientId, String allergen, String reaction) {}
    public record VitalRequest(Long patientId, Long visitId, String type, String value) {}
    public record LabResultRequest(Long patientId, String testName, String resultValue, String unit) {}
    public record NoteRequest(Long patientId, Long visitId, String note) {}

    public record DashboardResponse(long patientCount, long appointmentCount, long visitCount, List<AppointmentResponse> upcomingAppointments) {}
}
