package com.hospital.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.hospital.model.PrescriptionMedication;

import lombok.AllArgsConstructor;

import java.util.List;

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
    // Get all medications for a prescription
    public List<PrescriptionMedication> getMedicationsByPrescription(int prescriptionId) {
        String sql = "SELECT * FROM prescription_medication WHERE prescription_id = ?";
        return jdbcTemplate.query(sql, rowMapper, prescriptionId);

    }

    // Delete all medications for a prescription
    public int deleteMedicationsByPrescription(int prescriptionId) {
        String sql = "DELETE FROM prescription_medication WHERE prescription_id = ?";
        return jdbcTemplate.update(sql, prescriptionId);
    }

    private final RowMapper<PrescriptionMedication> rowMapper = (rs, rowNum) -> {
        PrescriptionMedication pm = new PrescriptionMedication();
        pm.setPrescriptionId(rs.getInt("prescription_id"));
        pm.setMedicationId(rs.getInt("medication_id"));
        pm.setDosage(rs.getString("dosage"));
        return pm;
    };
}