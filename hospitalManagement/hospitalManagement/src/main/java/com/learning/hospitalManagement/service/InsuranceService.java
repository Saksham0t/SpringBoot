package com.learning.hospitalManagement.service;

import com.learning.hospitalManagement.entity.Insurance;
import com.learning.hospitalManagement.entity.Patient;
import com.learning.hospitalManagement.repository.InsuranceRepository;
import com.learning.hospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientId){
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found with id " +patientId));

        patient.setInsurance(insurance);
        insurance.setPatient(patient);  // Optional - bidirectional consistency maintenance
        return patient;
    }

    public Patient disaccociateInsuranceFromPatient(Long patientId){
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found with id: "+patientId));

        patient.setInsurance(null);
        return patient;
    }
}
