package com.demo.clinic.config;

import com.demo.clinic.entity.*;
import com.demo.clinic.repository.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SeedDataConfig {
    @Bean
    CommandLineRunner seed(AppUserRepository users, PatientRepository patients, AppointmentRepository appointments,
                           VisitRepository visits, DiagnosisRepository diagnoses, MedicationRepository medications,
                           AllergyRepository allergies, VitalRepository vitals, LabResultRepository labs,
                           ClinicalNoteRepository notes, PasswordEncoder passwordEncoder) {
        return args -> {
            if (users.count() > 0) return;

            createUser(users, passwordEncoder, "admin", "admin123", Role.ADMIN, "Admin User");
            createUser(users, passwordEncoder, "doctor", "doctor123", Role.DOCTOR, "Dr. Smith");
            createUser(users, passwordEncoder, "nurse", "nurse123", Role.NURSE, "Nurse Lee");
            createUser(users, passwordEncoder, "reception", "reception123", Role.RECEPTIONIST, "Reception Kim");

            for (int i = 1; i <= 12; i++) {
                Patient p = new Patient();
                p.setFirstName("Patient" + i);
                p.setLastName("Demo");
                p.setMrn("MRN" + (1000 + i));
                p.setDateOfBirth(LocalDate.now().minusYears(20 + i));
                p.setGender(i % 2 == 0 ? "F" : "M");
                p.setPhone("555-010" + i);
                p.setEmail("patient" + i + "@demo.local");
                p.setAddress("10" + i + " Demo Street");
                p = patients.save(p);

                Appointment appt = new Appointment();
                appt.setPatient(p);
                appt.setStartTime(LocalDateTime.now().plusDays(i % 4).plusHours(i));
                appt.setStatus("SCHEDULED");
                appt.setReason("Follow-up");
                appt = appointments.save(appt);

                Visit v = new Visit();
                v.setPatient(p);
                v.setAppointment(appt);
                v.setVisitTime(LocalDateTime.now().minusDays(i));
                v.setChiefComplaint("Routine check");
                v = visits.save(v);

                Diagnosis d = new Diagnosis();
                d.setPatient(p);
                d.setVisit(v);
                d.setCode("Z00." + i);
                d.setDescription("General examination");
                diagnoses.save(d);

                Medication m = new Medication();
                m.setPatient(p);
                m.setName("Medication " + i);
                m.setDosage("10mg");
                m.setFrequency("Daily");
                medications.save(m);

                Allergy a = new Allergy();
                a.setPatient(p);
                a.setAllergen("Pollen");
                a.setReaction("Sneezing");
                allergies.save(a);

                Vital vt = new Vital();
                vt.setPatient(p);
                vt.setVisit(v);
                vt.setType("BP");
                vt.setValue("120/80");
                vitals.save(vt);

                LabResult l = new LabResult();
                l.setPatient(p);
                l.setTestName("Hemoglobin");
                l.setResultValue("13." + i);
                l.setUnit("g/dL");
                labs.save(l);

                ClinicalNote n = new ClinicalNote();
                n.setPatient(p);
                n.setVisit(v);
                n.setNote("Patient stable and improving.");
                notes.save(n);
            }
        };
    }

    private void createUser(AppUserRepository users, PasswordEncoder encoder, String username, String password, Role role, String displayName) {
        AppUser u = new AppUser();
        u.setUsername(username);
        u.setPassword(encoder.encode(password));
        u.setRole(role);
        u.setDisplayName(displayName);
        users.save(u);
    }
}
