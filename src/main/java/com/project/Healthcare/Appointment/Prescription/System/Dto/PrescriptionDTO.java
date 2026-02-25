package com.project.Healthcare.Appointment.Prescription.System.Dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PrescriptionDTO {

    private Long id;
    private String medicines;
    private String notes;
    private Long appointmentId;
    private Long doctorId;
    private Long patientId;
}
