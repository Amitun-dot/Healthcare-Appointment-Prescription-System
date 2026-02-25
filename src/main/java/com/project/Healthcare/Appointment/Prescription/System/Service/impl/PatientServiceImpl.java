package com.project.Healthcare.Appointment.Prescription.System.Service.impl;

import com.project.Healthcare.Appointment.Prescription.System.Dto.Doctor.DoctorResponseDTO;
import com.project.Healthcare.Appointment.Prescription.System.Dto.Patient.PatientRequestDTO;
import com.project.Healthcare.Appointment.Prescription.System.Dto.Patient.PatientResponseDTO;
import com.project.Healthcare.Appointment.Prescription.System.Entity.Patient;
import com.project.Healthcare.Appointment.Prescription.System.Entity.User;
import com.project.Healthcare.Appointment.Prescription.System.Repository.DoctorRepository;
import com.project.Healthcare.Appointment.Prescription.System.Repository.PatientRepository;
import com.project.Healthcare.Appointment.Prescription.System.Repository.UserRepository;
import com.project.Healthcare.Appointment.Prescription.System.Service.ServiceInterf.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final UserRepository userRepository;
    private final DoctorRepository doctorRepository;

    @Override
    public PatientResponseDTO createProfile(PatientRequestDTO request) {

        String email = getLoggedInEmail();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Patient patient = new Patient();
        patient.setPhone(request.getPhone());
        patient.setAddress(request.getAddress());
        patient.setUser(user);

        Patient saved = patientRepository.save(patient);

        return mapToDTO(saved);
    }

    @Override
    public PatientResponseDTO getProfile() {

        String email = getLoggedInEmail();

        Patient patient = patientRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Patient profile not found"));

        return mapToDTO(patient);
    }

    @Override
    public PatientResponseDTO updateProfile(PatientRequestDTO request) {

        String email = getLoggedInEmail();

        Patient patient = patientRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        patient.setPhone(request.getPhone());
        patient.setAddress(request.getAddress());

        Patient updated = patientRepository.save(patient);

        return mapToDTO(updated);
    }

    private PatientResponseDTO mapToDTO(Patient patient) {

        return new PatientResponseDTO(
                patient.getId(),
                patient.getUser().getName(),  // 👈 Name comes from User
                patient.getPhone(),
                patient.getAddress()
        );
    }

    private String getLoggedInEmail() {

        Object principal = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        if (principal instanceof User user) {
            return user.getEmail();
        }

        throw new RuntimeException("User not authenticated");
    }

    @Override
    public List<DoctorResponseDTO> getAllDoctors() {

        return doctorRepository.findAll()
                .stream()
                .map(doctor -> new DoctorResponseDTO(
                        doctor.getId(),
                        doctor.getName(),
                        doctor.getSpecialization()
                ))
                .toList();
    }

    }

