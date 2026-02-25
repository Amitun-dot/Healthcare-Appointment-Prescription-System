package com.project.Healthcare.Appointment.Prescription.System.Service.impl;

import com.project.Healthcare.Appointment.Prescription.System.Entity.Appointment;
import com.project.Healthcare.Appointment.Prescription.System.Entity.Doctor;
import com.project.Healthcare.Appointment.Prescription.System.Entity.Patient;
import com.project.Healthcare.Appointment.Prescription.System.Repository.AppointmentRepository;
import com.project.Healthcare.Appointment.Prescription.System.Repository.DoctorRepository;
import com.project.Healthcare.Appointment.Prescription.System.Repository.PatientRepository;
import com.project.Healthcare.Appointment.Prescription.System.Service.ServiceInterf.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    @Override
    public Appointment bookAppointment(Long doctorId, Long patientId, Appointment appointment) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setStatus("BOOKED");

        return appointmentRepository.save(appointment);
    }

    @Override
    public List<Appointment> getPatientAppointments(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

    @Override
    public List<Appointment> getDoctorAppointments(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }

    @Override
    public Appointment updateStatus(Long appointmentId, String status) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appointment.setStatus(status);
        return appointmentRepository.save(appointment);
    }

    @Override
    public void cancelAppointment(Long appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appointment.setStatus("CANCELLED");
        appointmentRepository.save(appointment);
    }
}
