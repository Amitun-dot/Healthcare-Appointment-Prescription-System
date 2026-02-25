package com.project.Healthcare.Appointment.Prescription.System.Repository;

import com.project.Healthcare.Appointment.Prescription.System.Entity.Doctor;
import com.project.Healthcare.Appointment.Prescription.System.Entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface PatientRepository extends JpaRepository<Patient, Long> {

    Optional<Patient> findByUserEmail(String email);



}
