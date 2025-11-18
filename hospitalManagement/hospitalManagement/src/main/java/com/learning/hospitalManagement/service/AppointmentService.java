package com.learning.hospitalManagement.service;

import com.learning.hospitalManagement.entity.Appointment;
import com.learning.hospitalManagement.entity.Doctor;
import com.learning.hospitalManagement.entity.Patient;
import com.learning.hospitalManagement.repository.AppointmentRepository;
import com.learning.hospitalManagement.repository.DoctorRepository;
import com.learning.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;

    @Transactional
    public Appointment createNewAppointment(Appointment appointment, Long doctorId, Long patientId){
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        if(appointment.getId() != null) throw new IllegalArgumentException("Appointment is already there");

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        patient.getAppointments().add(appointment);  // to maintain consistency

        return appointmentRepository.save(appointment);

    }

    @Transactional
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId, Long doctorId){
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setDoctor(doctor); // it will automatically call the update, bcz it is dirty

        doctor.getAppointments().add(appointment);  // for bidirectional consistency

        return appointment;
    }
}
