package com.hospital.graphql.controllers;


import com.hospital.model.Prescription;
import com.hospital.model.PrescriptionMedication;
import com.hospital.model.dto.PrescriptionInput;
import com.hospital.model.dto.PrescriptionReportDTO;
import com.hospital.service.PrescriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class PrescriptionGraphQLController {

    private final PrescriptionService prescriptionService;

    @QueryMapping
    public Prescription prescriptionById(@Argument int id) {
        return prescriptionService.getPrescriptionById(id);
    }

    @QueryMapping
    public List<PrescriptionReportDTO> allPrescriptionReports() {
        return prescriptionService.getAllPrescriptionReports();
    }

    @QueryMapping
    public List<PrescriptionReportDTO> prescriptionsByPatient(@Argument int patientId) {
        return prescriptionService.getReportsByPatient(patientId);
    }

    @QueryMapping
    public List<PrescriptionReportDTO> prescriptionsByDoctor(@Argument int doctorId) {
        return prescriptionService.getReportsByDoctor(doctorId);
    }

    @MutationMapping
    public Prescription addPrescription(@Argument PrescriptionInput input) {
        Prescription prescription = new Prescription();
        prescription.setAppointmentId(input.getAppointmentId());

        List<PrescriptionMedication> medications = new ArrayList<>();
        for (PrescriptionInput.MedicationInput mi : input.getMedications()) {
            PrescriptionMedication pm = new PrescriptionMedication();
            pm.setMedicationId(mi.getMedicationId());
            pm.setDosage(mi.getDosage());
            medications.add(pm);
        }

        return prescriptionService.addPrescription(prescription, medications);
    }



    @MutationMapping
    public Boolean deletePrescription(@Argument int id) {
        prescriptionService.deletePrescription(id);
        return true;
    }
}

