package com.project.Healthcare.Appointment.Prescription.System.Service.ServiceInterf;

import com.project.Healthcare.Appointment.Prescription.System.Dto.PrescriptionDTO;
import com.project.Healthcare.Appointment.Prescription.System.Entity.Prescription;

import java.util.List;

public interface PrescriptionService {

    PrescriptionDTO createPrescription(Long appointmentId,
                                       String medicines,
                                       String notes);

    List<PrescriptionDTO> getByPatient(Long patientId);

    List<PrescriptionDTO> getByDoctor(Long doctorId);

    PrescriptionDTO updatePrescription(Long prescriptionId,
                                       String medicines,
                                       String notes);

    void deletePrescription(Long prescriptionId);
}
