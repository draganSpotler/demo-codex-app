package com.demo.clinic.controller;

import com.demo.clinic.dto.ClinicalDtos;
import com.demo.clinic.service.ClinicalService;
import com.demo.clinic.service.PatientService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clinical")
public class ClinicalController {
    private final ClinicalService clinicalService;
    private final PatientService patientService;

    public ClinicalController(ClinicalService clinicalService, PatientService patientService) {
        this.clinicalService = clinicalService;
        this.patientService = patientService;
    }

    @GetMapping("/dashboard")
    public ClinicalDtos.DashboardResponse dashboard() {
        return clinicalService.dashboard(patientService.list(null, org.springframework.data.domain.PageRequest.of(0,1)).getTotalElements());
    }

    @PostMapping("/appointments")
    public ClinicalDtos.AppointmentResponse createAppointment(@RequestBody ClinicalDtos.AppointmentRequest request) {
        return clinicalService.createAppointment(request);
    }

    @GetMapping("/appointments")
    public List<ClinicalDtos.AppointmentResponse> listAppointments() { return clinicalService.listAppointments(); }

    @PostMapping("/visits")
    public ClinicalDtos.VisitResponse createVisit(@RequestBody ClinicalDtos.VisitRequest request) { return clinicalService.createVisit(request); }

    @GetMapping("/visits")
    public List<ClinicalDtos.VisitResponse> listVisits() { return clinicalService.listVisits(); }

    @PostMapping("/diagnoses") public void addDiagnosis(@RequestBody ClinicalDtos.DiagnosisRequest request) { clinicalService.addDiagnosis(request); }
    @PostMapping("/medications") public void addMedication(@RequestBody ClinicalDtos.MedicationRequest request) { clinicalService.addMedication(request); }
    @PostMapping("/allergies") public void addAllergy(@RequestBody ClinicalDtos.AllergyRequest request) { clinicalService.addAllergy(request); }
    @PostMapping("/vitals") public void addVital(@RequestBody ClinicalDtos.VitalRequest request) { clinicalService.addVital(request); }
    @PostMapping("/labs") public void addLab(@RequestBody ClinicalDtos.LabResultRequest request) { clinicalService.addLabResult(request); }
    @PostMapping("/notes") public void addNote(@RequestBody ClinicalDtos.NoteRequest request) { clinicalService.addNote(request); }

    @GetMapping("/timeline/{patientId}")
    public ClinicalDtos.TimelineResponse timeline(@PathVariable Long patientId) { return clinicalService.timeline(patientId); }
}
