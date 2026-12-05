package com.hospital.management.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hospital.management.models.Appointment;
import com.hospital.management.models.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    Optional<Patient> findByPhoneNumberAndAadharCardNo(String phoneNumber, String aadharCardNo);

    List<Patient> findByVisitDate(LocalDate visitDate);

    boolean existsByAadharCardNo(String aadharCardNo);




}
