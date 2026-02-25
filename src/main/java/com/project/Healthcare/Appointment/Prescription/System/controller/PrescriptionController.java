package com.project.Healthcare.Appointment.Prescription.System.controller;
import com.project.Healthcare.Appointment.Prescription.System.Dto.PrescriptionDTO;
import com.project.Healthcare.Appointment.Prescription.System.Entity.Prescription;
import com.project.Healthcare.Appointment.Prescription.System.Service.ServiceInterf.PrescriptionService;
import com.project.Healthcare.Appointment.Prescription.System.payload.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/prescriptions")
@RequiredArgsConstructor
public class PrescriptionController {



    private final PrescriptionService prescriptionService;

    // Create a prescription
    @PostMapping("/create")
    public ApiResponse<PrescriptionDTO> createPrescription(
            @RequestParam Long appointmentId,
            @RequestParam String medicines,
            @RequestParam(required = false) String notes) {

        PrescriptionDTO prescription =
                prescriptionService.createPrescription(appointmentId, medicines, notes);

        return ApiResponse.<PrescriptionDTO>builder()
                .success(true)
                .message("Prescription created successfully")
                .data(prescription)
                .build();
    }

    // Get prescriptions by patient
    @GetMapping("/patient/{id}")
    public ApiResponse<List<PrescriptionDTO>> getByPatient(@PathVariable Long id) {

        List<PrescriptionDTO> prescriptions =
                prescriptionService.getByPatient(id);

        return ApiResponse.<List<PrescriptionDTO>>builder()
                .success(true)
                .message("Prescriptions fetched successfully")
                .data(prescriptions)
                .build();
    }

    // Get prescriptions by doctor
    @GetMapping("/doctor/{id}")
    public ApiResponse<List<PrescriptionDTO>> getByDoctor(@PathVariable Long id) {

        List<PrescriptionDTO> prescriptions =
                prescriptionService.getByDoctor(id);

        return ApiResponse.<List<PrescriptionDTO>>builder()
                .success(true)
                .message("Prescriptions fetched successfully")
                .data(prescriptions)
                .build();
    }

    // Update prescription
    @PatchMapping("/update/{id}")
    public ApiResponse<PrescriptionDTO> updatePrescription(
            @PathVariable Long id,
            @RequestParam String medicines,
            @RequestParam(required = false) String notes) {

        PrescriptionDTO updated =
                prescriptionService.updatePrescription(id, medicines, notes);

        return ApiResponse.<PrescriptionDTO>builder()
                .success(true)
                .message("Prescription updated successfully")
                .data(updated)
                .build();
    }

    // Delete prescription
    @DeleteMapping("/delete/{id}")
    public ApiResponse<String> deletePrescription(@PathVariable Long id) {

        prescriptionService.deletePrescription(id);

        return ApiResponse.<String>builder()
                .success(true)
                .message("Prescription deleted successfully")
                .data(null)
                .build();
    }
}
