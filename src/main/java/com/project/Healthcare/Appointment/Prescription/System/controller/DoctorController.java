package com.project.Healthcare.Appointment.Prescription.System.controller;

import com.project.Healthcare.Appointment.Prescription.System.Entity.Doctor;
import com.project.Healthcare.Appointment.Prescription.System.Service.ServiceInterf.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/doctors")
@RequiredArgsConstructor
public class DoctorController {


    private final DoctorService doctorService;

    // 👑 ADMIN ONLY
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<Doctor> createDoctor(@RequestBody Doctor doctor){
        return ResponseEntity.ok(doctorService.saveDoctor(doctor));
    }

    // 👑 ADMIN + 🧑 PATIENT
    @PreAuthorize("hasAnyRole('ADMIN','PATIENT')")
    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors(){
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }

    // 👑 ADMIN + 🧑 PATIENT
    @PreAuthorize("hasAnyRole('ADMIN','PATIENT')")
    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable Long id){
        return ResponseEntity.ok(doctorService.getDoctorById(id));
    }

    // 👑 ADMIN ONLY
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(@PathVariable Long id,
                                               @RequestBody Doctor doctor){
        return ResponseEntity.ok(doctorService.updateDoctor(id, doctor));
    }

    // 👑 ADMIN ONLY
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDoctor(@PathVariable Long id){
        doctorService.deleteDoctor(id);
        return ResponseEntity.ok("Doctor deleted successfully");
    }
}
