package com.hospital.controller;

import com.hospital.model.Prescription;
import com.hospital.model.PrescriptionMedication;
import com.hospital.model.dto.PrescriptionInput;
import com.hospital.model.dto.PrescriptionReportDTO;
import com.hospital.service.PrescriptionService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/prescription")
@RequiredArgsConstructor
@Tag(name = "Prescription Endpoint", description = "various operations for prescriptions")

public class PrescriptionRestController {

    private final PrescriptionService prescriptionService;

    @Operation(summary = "Get Prescription by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Prescription found"),
            @ApiResponse(responseCode = "404", description = "Prescription not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Prescription> getPrescriptionById(@PathVariable int id) {
        Prescription prescription = prescriptionService.getPrescriptionById(id);
        if (prescription == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(prescription);
    }

    @Operation(summary = "Get all Prescription Reports")
    @ApiResponse(responseCode = "200", description = "List of all prescription reports")
    @GetMapping("/reports")
    public ResponseEntity<List<PrescriptionReportDTO>> allReports() {
        List<PrescriptionReportDTO> reports = prescriptionService.getAllPrescriptionReports();
        return ResponseEntity.ok(reports);
    }

    @Operation(summary = "Get Prescription Reports by Patient ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "List of prescription reports for patient"),
            @ApiResponse(responseCode = "404", description = "No reports found for the given patient")
    })
    @GetMapping("/reports/patient/{patientId}")
    public ResponseEntity<List<PrescriptionReportDTO>> reportsByPatient(@PathVariable int patientId) {
        List<PrescriptionReportDTO> reports = prescriptionService.getReportsByPatient(patientId);
        if (reports.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(reports);
    }

    @Operation(summary = "Get Prescription Reports by Doctor ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "List of prescription reports for doctor"),
            @ApiResponse(responseCode = "404", description = "No reports found for the given doctor")
    })
    @GetMapping("/reports/doctor/{doctorId}")
    public ResponseEntity<List<PrescriptionReportDTO>> reportsByDoctor(@PathVariable int doctorId) {
        List<PrescriptionReportDTO> reports = prescriptionService.getReportsByDoctor(doctorId);
        if (reports.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(reports);
    }

    @Operation(summary = "Add a new Prescription")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Prescription successfully created"),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    @PostMapping("/add")
    public ResponseEntity<Prescription> addPrescription(@RequestBody PrescriptionInput input) {
        if (input == null || input.getMedications() == null || input.getMedications().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        Prescription prescription = new Prescription();
        prescription.setAppointmentId(input.getAppointmentId());

        List<PrescriptionMedication> medications = new ArrayList<>();
        for (PrescriptionInput.MedicationInput mi : input.getMedications()) {
            PrescriptionMedication pm = new PrescriptionMedication();
            pm.setMedicationId(mi.getMedicationId());
            pm.setDosage(mi.getDosage());
            medications.add(pm);
        }

        Prescription saved = prescriptionService.addPrescription(prescription, medications);
        return ResponseEntity.ok(saved);
    }

    @Operation(summary = "Delete Prescription by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Prescription deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Prescription not found")
    })
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deletePrescription(@PathVariable int id) {
        boolean deleted = prescriptionService.deletePrescription(id);
        if (!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
