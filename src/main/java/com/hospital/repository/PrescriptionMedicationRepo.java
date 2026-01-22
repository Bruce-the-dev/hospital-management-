package com.hospital.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.hospital.model.PrescriptionMedication;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class PrescriptionMedicationRepo {
    private final JdbcTemplate jdbcTemplate;

    public void addMedicationToPrescription(PrescriptionMedication pm) {
        String sql = "INSERT INTO Prescription_Medication(prescription_id, medication_id, dosage) VALUES (?, ?, ?)";

        jdbcTemplate.update(sql,
                pm.getPrescriptionId(),
                pm.getMedicationId(),
                pm.getDosage());

    }

}