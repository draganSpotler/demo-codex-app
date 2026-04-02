package com.demo.clinic.service;

import com.demo.clinic.dto.PatientDtos;
import com.demo.clinic.entity.Patient;
import com.demo.clinic.exception.NotFoundException;
import com.demo.clinic.repository.PatientRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class PatientService {
    private final PatientRepository patientRepository;
    private final AuditService auditService;

    public PatientService(PatientRepository patientRepository, AuditService auditService) {
        this.patientRepository = patientRepository;
        this.auditService = auditService;
    }

    public Page<PatientDtos.PatientResponse> list(String search, Pageable pageable) {
        Page<Patient> page = (search == null || search.isBlank())
                ? patientRepository.findAll(pageable)
                : patientRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrMrnContainingIgnoreCase(search, search, search, pageable);
        return page.map(this::map);
    }

    public PatientDtos.PatientResponse get(Long id) {
        return map(findPatient(id));
    }

    public PatientDtos.PatientResponse create(PatientDtos.PatientRequest request) {
        Patient patient = new Patient();
        apply(patient, request);
        Patient saved = patientRepository.save(patient);
        auditService.log("PATIENT_CREATE", "Patient", saved.getId().toString());
        return map(saved);
    }

    public PatientDtos.PatientResponse update(Long id, PatientDtos.PatientRequest request) {
        Patient patient = findPatient(id);
        apply(patient, request);
        Patient saved = patientRepository.save(patient);
        auditService.log("PATIENT_UPDATE", "Patient", saved.getId().toString());
        return map(saved);
    }

    public void delete(Long id) {
        Patient patient = findPatient(id);
        patientRepository.delete(patient);
        auditService.log("PATIENT_DELETE", "Patient", id.toString());
    }

    public Patient findPatient(Long id) {
        return patientRepository.findById(id).orElseThrow(() -> new NotFoundException("Patient not found: " + id));
    }

    private void apply(Patient patient, PatientDtos.PatientRequest request) {
        patient.setFirstName(request.firstName());
        patient.setLastName(request.lastName());
        patient.setMrn(request.mrn());
        patient.setDateOfBirth(request.dateOfBirth());
        patient.setGender(request.gender());
        patient.setPhone(request.phone());
        patient.setEmail(request.email());
        patient.setAddress(request.address());
    }

    private PatientDtos.PatientResponse map(Patient p) {
        return new PatientDtos.PatientResponse(p.getId(), p.getFirstName(), p.getLastName(), p.getMrn(), p.getDateOfBirth(), p.getGender(), p.getPhone(), p.getEmail(), p.getAddress(), p.getCreatedAt());
    }
}
