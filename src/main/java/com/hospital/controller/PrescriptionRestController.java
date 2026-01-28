package com.hospital.controller;

import com.hospital.model.Prescription;
import com.hospital.model.PrescriptionMedication;
import com.hospital.model.dto.PrescriptionInput;
import com.hospital.model.dto.PrescriptionReportDTO;
import com.hospital.service.PrescriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/prescription")
@RequiredArgsConstructor
public class PrescriptionRestController {

    private final PrescriptionService prescriptionService;

    @GetMapping("/{id}")
    public ResponseEntity<Prescription> getPrescriptionById(@PathVariable int id) {
        return ResponseEntity.ok(prescriptionService.getPrescriptionById(id));
    }

    @GetMapping("/reports")
    public ResponseEntity<List<PrescriptionReportDTO>> allReports() {
        return ResponseEntity.ok(prescriptionService.getAllPrescriptionReports());
    }

    @GetMapping("/reports/patient/{patientId}")
    public ResponseEntity<List<PrescriptionReportDTO>> reportsByPatient(@PathVariable int patientId) {
        return ResponseEntity.ok(prescriptionService.getReportsByPatient(patientId));
    }

    @GetMapping("/reports/doctor/{doctorId}")
    public ResponseEntity<List<PrescriptionReportDTO>> reportsByDoctor(@PathVariable int doctorId) {
        return ResponseEntity.ok(prescriptionService.getReportsByDoctor(doctorId));
    }

    @PostMapping("/add")
    public ResponseEntity<Prescription> addPrescription(@RequestBody PrescriptionInput input) {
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


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deletePrescription(@PathVariable int id) {
        prescriptionService.deletePrescription(id);
        return ResponseEntity.noContent().build();
    }
}

