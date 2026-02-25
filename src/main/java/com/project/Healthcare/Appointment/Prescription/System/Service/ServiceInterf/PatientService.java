package com.project.Healthcare.Appointment.Prescription.System.Service.ServiceInterf;

import com.project.Healthcare.Appointment.Prescription.System.Dto.Doctor.DoctorResponseDTO;
import com.project.Healthcare.Appointment.Prescription.System.Dto.Patient.PatientRequestDTO;
import com.project.Healthcare.Appointment.Prescription.System.Dto.Patient.PatientResponseDTO;

import java.util.List;

public interface PatientService {

    PatientResponseDTO createProfile(PatientRequestDTO request);

    PatientResponseDTO getProfile();

    PatientResponseDTO updateProfile(PatientRequestDTO request);

    List<DoctorResponseDTO> getAllDoctors();

}
