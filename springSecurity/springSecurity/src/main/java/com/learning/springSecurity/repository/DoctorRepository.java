package com.learning.springSecurity.repository;

import com.learning.springSecurity.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}