package com.project.Healthcare.Appointment.Prescription.System.Repository;

import com.project.Healthcare.Appointment.Prescription.System.Entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    List<Doctor> findBySpecialization(String specialization);
}
