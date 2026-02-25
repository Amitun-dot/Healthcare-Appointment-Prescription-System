package com.project.Healthcare.Appointment.Prescription.System.Dto.Patient;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Getter;

@Getter
public class PatientResponseDTO {

    private Long id;
    private String name;
    private String phone;
    private String address;

    public PatientResponseDTO() {
    }

    public PatientResponseDTO(Long id, String name, String phone, String address) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.address = address;
    }
}
