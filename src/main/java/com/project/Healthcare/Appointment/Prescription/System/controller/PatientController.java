package com.project.Healthcare.Appointment.Prescription.System.controller;

import com.project.Healthcare.Appointment.Prescription.System.Dto.Patient.PatientRequestDTO;
import com.project.Healthcare.Appointment.Prescription.System.Dto.Patient.PatientResponseDTO;
import com.project.Healthcare.Appointment.Prescription.System.Entity.Doctor;
import com.project.Healthcare.Appointment.Prescription.System.Service.ServiceInterf.DoctorService;
import com.project.Healthcare.Appointment.Prescription.System.Service.ServiceInterf.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;
    private final DoctorService doctorService;

    @GetMapping("/profile")
    public ResponseEntity<?> getProfile(){
        return ResponseEntity.ok(patientService.getProfile());
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateProfile(@RequestBody PatientRequestDTO patientRequestDTO){
        return ResponseEntity.ok(patientService.updateProfile(patientRequestDTO));
    }

    @GetMapping("/doctors")
    public ResponseEntity<?> getAllDoctors(){
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }

    @PostMapping("/doctors")
    public ResponseEntity<Doctor> createDoctor(@RequestBody Doctor doctor){
        return ResponseEntity.ok(doctorService.saveDoctor(doctor));
    }

    @PostMapping("/profile")
    public ResponseEntity<PatientResponseDTO> createProfile(@RequestBody PatientRequestDTO patientRequestDTO){
        return ResponseEntity.ok(patientService.createProfile(patientRequestDTO));
    }

}
