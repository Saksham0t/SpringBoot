package com.learning.hospitalManagement.repository;

import com.learning.hospitalManagement.entity.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    Patient findByName(String name);

    List<Patient> findByBirthDateOrEmail(LocalDate birthDate, String email);
    List<Patient> findByBirthDateBetween(LocalDate startDate, LocalDate endDate);
    List<Patient> findByNameContainingOrderByIdDesc(String query);

    @Query(
            value = "SELECT * FROM patient order by id",
            countQuery = "SELECT count(*) FROM patient",
            nativeQuery = true
    )
    Page<Patient> findAllPatients(Pageable pageable);

}
