package com.hospital.repository;

import com.hospital.model.Patient;

import lombok.AllArgsConstructor;

import java.sql.*;
import java.util.List;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
public class PatientRepo {
    private JdbcTemplate jdbcTemplate;

 public boolean addPatient(Patient patient) {
     KeyHolder keyHolder = new GeneratedKeyHolder();
   
    String sql = "Insert into Patient(first_name, last_name, gender, date_of_birth, phone, email)" + "Values(?,?,?,?,?,?)";
    int rowsAffected = jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, patient.getFirstName());
            ps.setString(2, patient.getLastName());
            ps.setString(3, String.valueOf(patient.getGender()));
            ps.setDate(4, java.sql.Date.valueOf(patient.getDateOfBirth()));
            ps.setString(5, patient.getPhone());
            ps.setString(6, patient.getEmail());
            return ps;
        }, keyHolder);

    if (rowsAffected > 0) {
            Number key = keyHolder.getKey();
            if (key != null) {
                patient.setPatientId(key.intValue()); // update Patient object with DB ID
            }
            return true;
        }
        return false;
    }


    public Patient getPatient(int patientId) throws SQLException {
        String sql = "SELECT * FROM Patient WHERE patient_id = ?";
       try {
        return jdbcTemplate.queryForObject(sql, ROW_MAPPER,patientId);
       } catch (EmptyResultDataAccessException e) {
        return null;
       }
    }

    public List<Patient> getAllPatients() {
        String sql = "SELECT * from Patient";
return jdbcTemplate.query(sql, ROW_MAPPER);
        // System.out.println("Patients loaded: " + jdbcTemplate.getFetchSize());
    }


    public boolean deleteById(int id) {
        String sql = "DELETE FROM Patient WHERE patient_id=?";
        return jdbcTemplate.update(sql, id)>0 ;
    }

    public boolean updatePatient(Patient patient) {
        String sql = "UPDATE Patient SET first_name=?, last_name=?, gender=?, date_of_birth=?, phone=?, email=? " +
                "WHERE patient_id=?";
        int rowsAffected= jdbcTemplate.update(sql, patient.getFirstName(),
             patient.getLastName(),
            String.valueOf(patient.getGender()),
            Date.valueOf(patient.getDateOfBirth()),
            patient.getPhone(),
            patient.getEmail(),
            patient.getPatientId());

            System.out.println(rowsAffected);
            return rowsAffected > 0;
    }

    private final RowMapper<Patient> ROW_MAPPER = (rs, rowNum) -> {
    Patient patient = new Patient();
    patient.setPatientId(rs.getInt("patient_id"));
      patient.setFirstName(rs.getString("first_name"));
        patient.setLastName(rs.getString("last_name"));
        // Safe gender handling
        String genderStr = rs.getString("gender");
        if (genderStr != null && !genderStr.isEmpty()) {
            patient.setGender(genderStr.charAt(0));
        }
        Date dob = rs.getDate("date_of_birth");
        if (dob != null) {
            patient.setDateOfBirth(dob.toLocalDate());
        }
        patient.setPhone(rs.getString("phone"));
        patient.setEmail(rs.getString("email"));
        return patient;
};
}

