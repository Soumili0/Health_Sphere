package com.miliproject.springboot.backend.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.miliproject.springboot.backend.model.Prescription;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
    List<Prescription> findByPatientId(Long patientId);
    List<Prescription> findByDoctorId(Long doctorId);
}