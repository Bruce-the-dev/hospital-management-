package com.hospital.repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import com.hospital.model.Doctor;

import lombok.RequiredArgsConstructor;



@RequiredArgsConstructor
@Repository
public class DoctorRepo {
    private final JdbcTemplate jdbcTemplate;

    public boolean addDoctor(Doctor doctor) {
        String sql = "INSERT INTO Doctor(first_name, last_name, specialization, department_id) VALUES (?, ?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        int rowsAffected = jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, doctor.getFirstName());
            ps.setString(2, doctor.getLastName());
            ps.setString(3, doctor.getSpecialization());
            ps.setInt(4, doctor.getDepartmentId());

            return ps;
        }, keyHolder);

        if (rowsAffected > 0) {
            // Set the generated ID back to the doctor object
            doctor.setDoctorId(keyHolder.getKey().intValue());
            return true;
        }
        return false;

    }

    public Doctor getDoctorById(int id) {
        String sql = "SELECT * FROM Doctor WHERE doctor_id=?";
        return jdbcTemplate.queryForObject(sql, mapper, id);

    }

    public List<Doctor> getAllDoctors() {
        String sql = "SELECT * FROM Doctor";
        return jdbcTemplate.query(sql, mapper);
    }

    public boolean updateDoctor(Doctor doctor) {
        String sql = "UPDATE Doctor SET first_name=?, last_name=?, specialization=?, department_id=? WHERE doctor_id=?";
        int rowsAffected = jdbcTemplate.update(sql,
    doctor.getFirstName(),
    doctor.getLastName(),
    doctor.getSpecialization(),
    doctor.getDepartmentId(),
 doctor.getDoctorId());
        return rowsAffected > 0;
    }

    public boolean deleteDoctor(int id) {
        String sql = "DELETE FROM Doctor WHERE doctor_id=?";

        return jdbcTemplate.update(sql, id) > 0;
    }

    private final RowMapper<Doctor> mapper = (rs, rowNum) -> {
        Doctor d = new Doctor();
        d.setDoctorId(rs.getInt("doctor_id"));
        d.setFirstName(rs.getString("first_name"));
        d.setLastName(rs.getString("last_name"));
        d.setSpecialization(rs.getString("specialization"));
        d.setDepartmentId(rs.getInt("department_id"));
        return d;
    };

}
