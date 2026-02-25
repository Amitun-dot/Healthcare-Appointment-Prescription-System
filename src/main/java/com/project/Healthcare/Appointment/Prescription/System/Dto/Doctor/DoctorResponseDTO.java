package com.project.Healthcare.Appointment.Prescription.System.Dto.Doctor;

import lombok.Getter;

@Getter
public class DoctorResponseDTO {

    private Long id;
    private String name;
    private String contact;

    public DoctorResponseDTO(Long id, String name, String contact) {
        this.id = id;
        this.name = name;
        this.contact = contact;
    }

}
