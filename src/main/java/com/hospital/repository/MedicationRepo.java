package com.hospital.repository;

import java.sql.PreparedStatement;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.hospital.model.Medication;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class MedicationRepo {

    private final JdbcTemplate jdbcTemplate;

    public Medication addMedication(Medication medication) {
        String sql = "INSERT INTO medication (name, description) VALUES (?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

       int rowsAffected= jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    sql,
                    new String[] {"medication_id"});
            ps.setString(1, medication.getName());
            ps.setString(2, medication.getDescription());
            return ps;
        }, keyHolder);
        if (rowsAffected > 0) {
            Number key = keyHolder.getKey();
            if (key != null) {
                medication.setMedicationId(key.intValue()); // update Patient object with DB ID
        return medication;
            }
    }
        return  null;
    }

    public List<Medication> getAllMedications() {
        String sql = "SELECT * FROM Medication";

        return jdbcTemplate.query(sql, (rs, rowNum) -> new Medication(
                rs.getInt("medication_id"),
                rs.getString("name"),
                rs.getString("description")));
    }

    public Medication getMedicationById(int id) {
        String sql = "SELECT * FROM medication WHERE medication_id = ?";
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            return new Medication(
                    rs.getInt("medication_id"),
                    rs.getString("name"),
                    rs.getString("description"));
        }, id);
    }

    public boolean deleteMedication(int medicationId) {
        String sql = "DELETE FROM medication WHERE medication_id = ?";
        int rowsAffected = jdbcTemplate.update(sql,
                medicationId);

        return rowsAffected > 0;
    }

    public boolean updateMedication(Medication selected) {
        String sql = "UPDATE medication SET name=?,description=? WHERE medication_id =?";
        int rowsAffected = jdbcTemplate.update(sql,

                selected.getName(),
                selected.getDescription(),
                selected.getMedicationId());

        return rowsAffected > 0;
    }
}
