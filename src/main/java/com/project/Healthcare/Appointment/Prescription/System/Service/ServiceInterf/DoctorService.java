package com.project.Healthcare.Appointment.Prescription.System.Service.ServiceInterf;

import com.project.Healthcare.Appointment.Prescription.System.Entity.Doctor;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface DoctorService {

    Doctor saveDoctor(Doctor doctor);

    List<Doctor> getAllDoctors();

    Doctor getDoctorById(Long id);

    Doctor updateDoctor(Long id, Doctor doctor);

    void deleteDoctor(Long id);
}
