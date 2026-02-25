package com.project.Healthcare.Appointment.Prescription.System.Service.impl;

import com.project.Healthcare.Appointment.Prescription.System.Dto.LoginRequest;
import com.project.Healthcare.Appointment.Prescription.System.Dto.RegisterRequest;
import com.project.Healthcare.Appointment.Prescription.System.Entity.Role;
import com.project.Healthcare.Appointment.Prescription.System.Entity.User;
import com.project.Healthcare.Appointment.Prescription.System.Repository.RoleRepository;
import com.project.Healthcare.Appointment.Prescription.System.Repository.UserRepository;
import com.project.Healthcare.Appointment.Prescription.System.Security.JwtService;
import com.project.Healthcare.Appointment.Prescription.System.Service.ServiceInterf.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public  class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;


    @Override
    public User registerPatient(User user) {
        return null;
    }

    @Override
    public User registerDoctor(User user) {
        return null;
    }

    @Override
    public String login(String email, String password) {
        return "";
    }

    @Override
    public String register(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        Role role = roleRepository.findByName(request.getRole())
                .orElseThrow(() -> new RuntimeException("Role not found"));

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(role);

        userRepository.save(user);

        return "User registered successfully";

    }

    @Override
    public String login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return jwtService.generateToken(user.getEmail());
    }
}
