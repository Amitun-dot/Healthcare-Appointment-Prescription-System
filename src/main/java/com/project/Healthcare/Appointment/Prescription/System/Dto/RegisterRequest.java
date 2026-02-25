package com.project.Healthcare.Appointment.Prescription.System.Dto;

import lombok.Data;

@Data
public class RegisterRequest {

    private String name;
    private String email;
    private String password;
    private String role; // ADMIN / DOCTOR / PATIENT
}
