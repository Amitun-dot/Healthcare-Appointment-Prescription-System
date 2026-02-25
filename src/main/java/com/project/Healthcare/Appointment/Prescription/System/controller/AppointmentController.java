package com.project.Healthcare.Appointment.Prescription.System.controller;

import com.project.Healthcare.Appointment.Prescription.System.Entity.Appointment;
import com.project.Healthcare.Appointment.Prescription.System.Service.ServiceInterf.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    // Book Appointment
    @PostMapping("/book")
    public ResponseEntity<Appointment> bookAppointment(
            @RequestParam Long doctorId,
            @RequestParam Long patientId,
            @RequestBody Appointment appointment) {

        return ResponseEntity.ok(
                appointmentService.bookAppointment(doctorId, patientId, appointment)
        );
    }

    // Get appointments of patient
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Appointment>> getPatientAppointments(@PathVariable Long patientId) {
        return ResponseEntity.ok(appointmentService.getPatientAppointments(patientId));
    }

    // Get appointments of doctor
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<Appointment>> getDoctorAppointments(@PathVariable Long doctorId) {
        return ResponseEntity.ok(appointmentService.getDoctorAppointments(doctorId));
    }

    // Update appointment status
    @PutMapping("/status/{appointmentId}")
    public ResponseEntity<Appointment> updateStatus(
            @PathVariable Long appointmentId,
            @RequestParam String status) {

        return ResponseEntity.ok(
                appointmentService.updateStatus(appointmentId, status)
        );
    }

    // Cancel appointment
    @DeleteMapping("/{appointmentId}")
    public ResponseEntity<String> cancelAppointment(@PathVariable Long appointmentId) {
        appointmentService.cancelAppointment(appointmentId);
        return ResponseEntity.ok("Appointment cancelled successfully");
    }
}
