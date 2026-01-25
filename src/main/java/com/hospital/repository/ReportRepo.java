package com.hospital.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.hospital.model.dto.MedicationUsageDTO;
import com.hospital.model.dto.PatientPrescriptionDTO;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class ReportRepo {

    private final JdbcTemplate jdbcTemplate;

    public List<MedicationUsageDTO> getMedicationUsage() {
        String sql = """
                    SELECT m.name, COUNT(pm.medication_id) AS times_used
                    FROM prescription_medication pm
                    JOIN medication m ON pm.medication_id = m.medication_id
                    GROUP BY m.name
                    ORDER BY times_used DESC
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> new MedicationUsageDTO(
                rs.getString("name"),
                rs.getInt("times_used")));
    }

    public List<PatientPrescriptionDTO> getPrescriptionsPerPatient() {
        String sql = """
                    SELECT p.first_name, p.last_name, COUNT(pr.prescription_id) AS total
                    FROM prescription pr
                    JOIN appointment a ON pr.appointment_id = a.appointment_id
                    JOIN patient p ON a.patient_id = p.patient_id
                    GROUP BY p.first_name, p.last_name
                    ORDER BY total DESC
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> new PatientPrescriptionDTO(
                rs.getString("first_name") + " " + rs.getString("last_name"),
                rs.getInt("total")));
    }

}
