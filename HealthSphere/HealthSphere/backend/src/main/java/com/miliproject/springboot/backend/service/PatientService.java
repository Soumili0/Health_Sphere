package com.miliproject.springboot.backend.service;


import com.miliproject.springboot.backend.model.Patient;
import com.miliproject.springboot.backend.model.User;
import com.miliproject.springboot.backend.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PatientService {
    private final PatientRepository repo;
    private final AuditLogService auditLogService;

    public PatientService(PatientRepository repo, AuditLogService auditLogService) {
        this.repo = repo;
        this.auditLogService = auditLogService;
    }

    public Patient save(Patient patient, User actor) {
        Patient saved = repo.save(patient);
        auditLogService.log(actor, "CREATE_PATIENT", "patients", saved.getId(), null);
        return saved;
    }

    public Optional<Patient> findByUserId(Long userId) {
        return repo.findByUserId(userId);
    }
}