package com.project.Healthcare.Appointment.Prescription.System.Service.ServiceInterf;

import com.project.Healthcare.Appointment.Prescription.System.Entity.Appointment;

import java.util.List;

public interface AppointmentService {

    Appointment bookAppointment(Long doctorId, Long patientId, Appointment appointment);

    List<Appointment> getPatientAppointments(Long patientId);

    List<Appointment> getDoctorAppointments(Long doctorId);

    Appointment updateStatus(Long appointmentId, String status);

    void cancelAppointment(Long appointmentId);
}


