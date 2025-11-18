package com.learning.hospitalManagement.service;

import com.learning.hospitalManagement.entity.Patient;
import com.learning.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    @Transactional
    public Patient getPatientById(Long id){

        Patient p1 = patientRepository.findById(id).orElseThrow();
        Patient p2 = patientRepository.findById(id).orElseThrow();

        System.out.println(p1 == p2);

        p1.setName("Saksham");

//        patientRespository.save(p1);  --> No need to save bcz of persistent state and dirty checking

        return p1;
    }
}
