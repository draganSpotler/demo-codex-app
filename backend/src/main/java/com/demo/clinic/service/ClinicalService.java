package com.demo.clinic.service;

import com.demo.clinic.dto.ClinicalDtos;
import com.demo.clinic.entity.*;
import com.demo.clinic.exception.NotFoundException;
import com.demo.clinic.repository.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ClinicalService {
    private final PatientService patientService;
    private final AppointmentRepository appointmentRepository;
    private final VisitRepository visitRepository;
    private final DiagnosisRepository diagnosisRepository;
    private final MedicationRepository medicationRepository;
    private final AllergyRepository allergyRepository;
    private final VitalRepository vitalRepository;
    private final LabResultRepository labResultRepository;
    private final ClinicalNoteRepository noteRepository;
    private final AuditService auditService;

    public ClinicalService(PatientService patientService, AppointmentRepository appointmentRepository, VisitRepository visitRepository,
                           DiagnosisRepository diagnosisRepository, MedicationRepository medicationRepository,
                           AllergyRepository allergyRepository, VitalRepository vitalRepository,
                           LabResultRepository labResultRepository, ClinicalNoteRepository noteRepository, AuditService auditService) {
        this.patientService = patientService;
        this.appointmentRepository = appointmentRepository;
        this.visitRepository = visitRepository;
        this.diagnosisRepository = diagnosisRepository;
        this.medicationRepository = medicationRepository;
        this.allergyRepository = allergyRepository;
        this.vitalRepository = vitalRepository;
        this.labResultRepository = labResultRepository;
        this.noteRepository = noteRepository;
        this.auditService = auditService;
    }

    public ClinicalDtos.AppointmentResponse createAppointment(ClinicalDtos.AppointmentRequest request) {
        Appointment appointment = new Appointment();
        appointment.setPatient(patientService.findPatient(request.patientId()));
        appointment.setStartTime(request.startTime());
        appointment.setStatus(request.status());
        appointment.setReason(request.reason());
        appointment = appointmentRepository.save(appointment);
        auditService.log("APPOINTMENT_CREATE", "Appointment", appointment.getId().toString());
        return mapAppointment(appointment);
    }

    public List<ClinicalDtos.AppointmentResponse> listAppointments() {
        return appointmentRepository.findAll().stream().map(this::mapAppointment).toList();
    }

    public ClinicalDtos.VisitResponse createVisit(ClinicalDtos.VisitRequest request) {
        Visit visit = new Visit();
        visit.setPatient(patientService.findPatient(request.patientId()));
        if (request.appointmentId() != null) {
            visit.setAppointment(appointmentRepository.findById(request.appointmentId())
                    .orElseThrow(() -> new NotFoundException("Appointment not found")));
        }
        visit.setVisitTime(request.visitTime());
        visit.setChiefComplaint(request.chiefComplaint());
        visit = visitRepository.save(visit);
        auditService.log("VISIT_CREATE", "Visit", visit.getId().toString());
        return new ClinicalDtos.VisitResponse(visit.getId(), visit.getPatient().getId(), visit.getVisitTime(), visit.getChiefComplaint());
    }

    public List<ClinicalDtos.VisitResponse> listVisits() {
        return visitRepository.findAll().stream()
                .map(v -> new ClinicalDtos.VisitResponse(v.getId(), v.getPatient().getId(), v.getVisitTime(), v.getChiefComplaint()))
                .toList();
    }

    public void addDiagnosis(ClinicalDtos.DiagnosisRequest request) {
        Diagnosis d = new Diagnosis();
        d.setPatient(patientService.findPatient(request.patientId()));
        if (request.visitId() != null) d.setVisit(visitRepository.findById(request.visitId()).orElse(null));
        d.setCode(request.code());
        d.setDescription(request.description());
        diagnosisRepository.save(d);
    }
    public void addMedication(ClinicalDtos.MedicationRequest request) {
        Medication m = new Medication();
        m.setPatient(patientService.findPatient(request.patientId()));
        m.setName(request.name());
        m.setDosage(request.dosage());
        m.setFrequency(request.frequency());
        medicationRepository.save(m);
    }
    public void addAllergy(ClinicalDtos.AllergyRequest request) {
        Allergy a = new Allergy();
        a.setPatient(patientService.findPatient(request.patientId()));
        a.setAllergen(request.allergen());
        a.setReaction(request.reaction());
        allergyRepository.save(a);
    }
    public void addVital(ClinicalDtos.VitalRequest request) {
        Vital v = new Vital();
        v.setPatient(patientService.findPatient(request.patientId()));
        if (request.visitId() != null) v.setVisit(visitRepository.findById(request.visitId()).orElse(null));
        v.setType(request.type());
        v.setValue(request.value());
        vitalRepository.save(v);
    }
    public void addLabResult(ClinicalDtos.LabResultRequest request) {
        LabResult l = new LabResult();
        l.setPatient(patientService.findPatient(request.patientId()));
        l.setTestName(request.testName());
        l.setResultValue(request.resultValue());
        l.setUnit(request.unit());
        labResultRepository.save(l);
    }
    public void addNote(ClinicalDtos.NoteRequest request) {
        ClinicalNote n = new ClinicalNote();
        n.setPatient(patientService.findPatient(request.patientId()));
        if (request.visitId() != null) n.setVisit(visitRepository.findById(request.visitId()).orElse(null));
        n.setNote(request.note());
        noteRepository.save(n);
    }

    public ClinicalDtos.TimelineResponse timeline(Long patientId) {
        List<ClinicalDtos.TimelineEntry> entries = new ArrayList<>();
        visitRepository.findByPatientIdOrderByVisitTimeDesc(patientId)
                .forEach(v -> entries.add(new ClinicalDtos.TimelineEntry("VISIT", v.getChiefComplaint(), v.getCreatedAt())));
        diagnosisRepository.findByPatientIdOrderByCreatedAtDesc(patientId)
                .forEach(d -> entries.add(new ClinicalDtos.TimelineEntry("DIAGNOSIS", d.getCode() + " - " + d.getDescription(), d.getCreatedAt())));
        medicationRepository.findByPatientIdOrderByCreatedAtDesc(patientId)
                .forEach(m -> entries.add(new ClinicalDtos.TimelineEntry("MEDICATION", m.getName(), m.getCreatedAt())));
        labResultRepository.findByPatientIdOrderByCreatedAtDesc(patientId)
                .forEach(l -> entries.add(new ClinicalDtos.TimelineEntry("LAB", l.getTestName() + ": " + l.getResultValue(), l.getCreatedAt())));
        noteRepository.findByPatientIdOrderByCreatedAtDesc(patientId)
                .forEach(n -> entries.add(new ClinicalDtos.TimelineEntry("NOTE", n.getNote(), n.getCreatedAt())));
        entries.sort(Comparator.comparing(ClinicalDtos.TimelineEntry::createdAt).reversed());
        return new ClinicalDtos.TimelineResponse(patientId, entries);
    }

    public ClinicalDtos.DashboardResponse dashboard(long patientCount) {
        List<ClinicalDtos.AppointmentResponse> upcoming = appointmentRepository
                .findTop10ByStartTimeAfterOrderByStartTimeAsc(LocalDateTime.now())
                .stream().map(this::mapAppointment).toList();
        return new ClinicalDtos.DashboardResponse(patientCount, appointmentRepository.count(), visitRepository.count(), upcoming);
    }

    private ClinicalDtos.AppointmentResponse mapAppointment(Appointment a) {
        return new ClinicalDtos.AppointmentResponse(a.getId(), a.getPatient().getId(), a.getStartTime(), a.getStatus(), a.getReason());
    }
}
