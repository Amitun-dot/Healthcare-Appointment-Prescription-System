package com.project.Healthcare.Appointment.Prescription.System.Service.ServiceInterf;

import com.project.Healthcare.Appointment.Prescription.System.Dto.LoginRequest;
import com.project.Healthcare.Appointment.Prescription.System.Dto.RegisterRequest;
import com.project.Healthcare.Appointment.Prescription.System.Entity.User;

public interface AuthService {

    User registerPatient(User user);

    User registerDoctor(User user);

    String login(String email, String password);

    String register(RegisterRequest request);

    String login(LoginRequest request);

}
