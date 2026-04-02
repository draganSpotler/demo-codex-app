package com.demo.clinic.controller;

import com.demo.clinic.dto.PatientDtos;
import com.demo.clinic.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patients")
public class PatientController {
    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping
    public Page<PatientDtos.PatientResponse> list(@RequestParam(required = false) String search,
                                                  @RequestParam(defaultValue = "0") int page,
                                                  @RequestParam(defaultValue = "10") int size) {
        return patientService.list(search, PageRequest.of(page, size));
    }

    @GetMapping("/{id}")
    public PatientDtos.PatientResponse get(@PathVariable Long id) { return patientService.get(id); }

    @PostMapping
    public PatientDtos.PatientResponse create(@Valid @RequestBody PatientDtos.PatientRequest request) { return patientService.create(request); }

    @PutMapping("/{id}")
    public PatientDtos.PatientResponse update(@PathVariable Long id, @Valid @RequestBody PatientDtos.PatientRequest request) { return patientService.update(id, request); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { patientService.delete(id); }
}
