package com.project.Healthcare.Appointment.Prescription.System.Service.impl;

import com.project.Healthcare.Appointment.Prescription.System.Dto.PrescriptionDTO;
import com.project.Healthcare.Appointment.Prescription.System.Entity.Appointment;
import com.project.Healthcare.Appointment.Prescription.System.Entity.Doctor;
import com.project.Healthcare.Appointment.Prescription.System.Entity.Patient;
import com.project.Healthcare.Appointment.Prescription.System.Entity.Prescription;
import com.project.Healthcare.Appointment.Prescription.System.Exception.ResourceAlreadyExistsException;
import com.project.Healthcare.Appointment.Prescription.System.Exception.ResourceNotFoundException;
import com.project.Healthcare.Appointment.Prescription.System.Repository.AppointmentRepository;
import com.project.Healthcare.Appointment.Prescription.System.Repository.PrescriptionRepository;
import com.project.Healthcare.Appointment.Prescription.System.Service.ServiceInterf.PrescriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final AppointmentRepository appointmentRepository;

    @Override
    public PrescriptionDTO createPrescription(Long appointmentId,
                                              String medicines,
                                              String notes) {

        if (prescriptionRepository.findByAppointmentId(appointmentId).isPresent()) {
            throw new ResourceAlreadyExistsException(
                    "Prescription already exists for this appointment");
        }

        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Appointment not found"));

        Doctor doctor = appointment.getDoctor();
        Patient patient = appointment.getPatient();

        Prescription prescription = new Prescription();
        prescription.setAppointment(appointment);
        prescription.setDoctor(doctor);
        prescription.setPatient(patient);
        prescription.setMedicines(medicines);
        prescription.setNotes(notes);

        Prescription saved = prescriptionRepository.save(prescription);

        return mapToDTO(saved);
    }

    @Override
    public List<PrescriptionDTO> getByPatient(Long patientId) {
        return prescriptionRepository.findByPatientId(patientId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public List<PrescriptionDTO> getByDoctor(Long doctorId) {
        return prescriptionRepository.findByDoctorId(doctorId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public PrescriptionDTO updatePrescription(Long id,
                                              String medicines,
                                              String notes) {

        Prescription prescription = prescriptionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Prescription not found"));

        prescription.setMedicines(medicines);
        prescription.setNotes(notes);

        Prescription updated = prescriptionRepository.save(prescription);

        return mapToDTO(updated);
    }

    @Override
    public void deletePrescription(Long id) {
        if (!prescriptionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Prescription not found");
        }
        prescriptionRepository.deleteById(id);
    }

    private PrescriptionDTO mapToDTO(Prescription prescription) {
        return PrescriptionDTO.builder()
                .id(prescription.getId())
                .medicines(prescription.getMedicines())
                .notes(prescription.getNotes())
                .appointmentId(prescription.getAppointment().getId())
                .doctorId(prescription.getDoctor().getId())
                .patientId(prescription.getPatient().getId())
                .build();
    }
}