package com.project.Healthcare.Appointment.Prescription.System.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Builder
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime appointmentDate;

    private String status; // BOOKED, CANCELLED, COMPLETED

    private String reason;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    @JsonBackReference
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    public Appointment() {}

    public Appointment(Long id, LocalDateTime appointmentDate, String status, String reason, Patient patient, Doctor doctor) {
        this.id = id;
        this.appointmentDate = appointmentDate;
        this.status = status;
        this.reason = reason;
        this.patient = patient;
        this.doctor = doctor;
    }

    public Long getId() { return id; }

    public LocalDateTime getAppointmentDate() { return appointmentDate; }

    public String getStatus() { return status; }

    public String getReason() { return reason; }

    public Patient getPatient() { return patient; }

    public Doctor getDoctor() { return doctor; }

    public void setId(Long id) { this.id = id; }

    public void setAppointmentDate(LocalDateTime appointmentDate) { this.appointmentDate = appointmentDate; }

    public void setStatus(String status) { this.status = status; }

    public void setReason(String reason) { this.reason = reason; }

    public void setPatient(Patient patient) { this.patient = patient; }

    public void setDoctor(Doctor doctor) { this.doctor = doctor; }

}
