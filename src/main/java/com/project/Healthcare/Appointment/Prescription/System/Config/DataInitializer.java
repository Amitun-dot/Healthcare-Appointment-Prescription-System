package com.project.Healthcare.Appointment.Prescription.System.Config;

import com.project.Healthcare.Appointment.Prescription.System.Entity.Role;
import com.project.Healthcare.Appointment.Prescription.System.Repository.RoleRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer {

    private final RoleRepository roleRepository;

    @PostConstruct
    public void initRoles() {

        if (roleRepository.findByName("ADMIN").isEmpty()) {
            roleRepository.save(new Role(null, "ADMIN"));
        }

        if (roleRepository.findByName("DOCTOR").isEmpty()) {
            roleRepository.save(new Role(null, "DOCTOR"));
        }

        if (roleRepository.findByName("PATIENT").isEmpty()) {
            roleRepository.save(new Role(null, "PATIENT"));
        }

        System.out.println("Roles initialized successfully");
    }
}
