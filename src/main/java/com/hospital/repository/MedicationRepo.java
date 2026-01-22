package com.hospital.repository;

import java.sql.PreparedStatement;
import java.sql.Statement;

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

    public int addMedication(Medication medication) {
        String sql = "INSERT INTO medication (name, description) VALUES (?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    sql,
                    Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, medication.getName());
            ps.setString(2, medication.getDescription());
            return ps;
        }, keyHolder);

        return keyHolder.getKey().intValue();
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
