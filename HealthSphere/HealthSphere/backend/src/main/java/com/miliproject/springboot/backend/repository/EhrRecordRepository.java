package com.miliproject.springboot.backend.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.miliproject.springboot.backend.model.Doctor;
import com.miliproject.springboot.backend.model.EhrRecord;

public interface EhrRecordRepository extends JpaRepository<EhrRecord, Long> {
    List<EhrRecord> findByPatientId(Long patientId);
    List<EhrRecord> findByDoctor(Doctor doctor);
}