package com.hospital.repository;

import com.hospital.model.Appointment;
import com.hospital.model.Status;
import com.hospital.model.dto.AppointmentReport;
import com.hospital.model.dto.FullAppointmentReport;


import lombok.RequiredArgsConstructor;

import java.sql.*;
import java.util.List;
import java.util.Objects;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class AppointmentRepo {

    private final JdbcTemplate jdbcTemplate;

    public Appointment addAppointment(Appointment appointment) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        String sql = """
                    INSERT INTO appointment (patient_id, doctor_id, appointment_date, status)
                    VALUES (?, ?, ?, ?)
                """;
        int rowsAffected = jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, appointment.getPatientId());
            ps.setInt(2, appointment.getDoctorId());
            ps.setTimestamp(3, Timestamp.valueOf(appointment.getAppointmentDate()));
            ps.setString(4, appointment.getStatus().name());

            return ps;
        }, keyHolder);

        if (rowsAffected > 0) {
            appointment.setAppointmentId(Objects.requireNonNull(keyHolder.getKey()).intValue());
            return appointment;
        }
        return null;
    }

    public Appointment getAppointmentById(int id) {
        String sql = "SELECT * FROM appointment WHERE appointment_id = ?";

        return jdbcTemplate.queryForObject(sql, mapAppointment,id);
            
    }

    public List<Appointment> getAllAppointments() {
        String sql = "SELECT * FROM appointment";

        return jdbcTemplate.query(sql, mapAppointment);
    }

    public boolean updateAppointment(Appointment appointment) {
        String sql = """
                    UPDATE appointment
                    SET patient_id = ?, doctor_id = ?, appointment_date = ?, status = ?
                    WHERE appointment_id = ?
                """;

        int rowsAffected = jdbcTemplate.update(sql,
                appointment.getPatientId(),
                appointment.getDoctorId(),
                Timestamp.valueOf(appointment.getAppointmentDate()),
                appointment.getStatus(),
                appointment.getAppointmentId());
        return rowsAffected > 0;

    }

    public boolean deleteAppointment(int id) {
        String sql = "DELETE FROM appointment WHERE appointment_id = ?";

        int rowsAffected = jdbcTemplate.update(sql, id);
        return rowsAffected > 0;
    }

    // Appointments for a patient (with doctor name)
    public List<AppointmentReport> getAppointmentsByPatient(int patientId) {

        String sql = """
                    SELECT a.appointment_id,
                           a.appointment_date,
                           a.status,
                           d.first_name AS doctor_first_name,
                           d.last_name  AS doctor_last_name
                    FROM appointment a
                    JOIN doctor d ON a.doctor_id = d.doctor_id
                    WHERE a.patient_id = ?
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> new AppointmentReport(
                rs.getInt("appointment_id"),
                rs.getTimestamp("appointment_date").toLocalDateTime(),
                Status.valueOf(rs.getString("status")),
                rs.getString("doctor_first_name") + " " +
                        rs.getString("doctor_last_name")),patientId);

    }

    //  Appointments for a doctor (with patient name)
    public List<AppointmentReport> getAppointmentsByDoctor(int doctorId) {

        String sql = """
                    SELECT a.appointment_id,
                           a.appointment_date,
                           a.status,
                           p.first_name AS patient_first_name,
                           p.last_name  AS patient_last_name
                    FROM appointment a
                    JOIN patient p ON a.patient_id = p.patient_id
                    WHERE a.doctor_id = ?
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> new AppointmentReport(
                rs.getInt("appointment_id"),
                rs.getTimestamp("appointment_date").toLocalDateTime(),
                Status.valueOf(rs.getString("status")),
                rs.getString("patient_first_name") + " " +
                        rs.getString("patient_last_name")),
                doctorId);

    }

    // Full appointment report (patient + doctor + department)
    public List<FullAppointmentReport> getFullAppointmentReport(int page, int pageSize) {

        String sql = """
                    SELECT a.appointment_id,
                           a.appointment_date,
                           a.status,
                           p.first_name AS patient_first,
                           p.last_name  AS patient_last,
                           d.first_name AS doctor_first,
                           d.last_name  AS doctor_last,
                           dept.name    AS department_name
                    FROM appointment a
                    JOIN patient p ON a.patient_id = p.patient_id
                    JOIN doctor d ON a.doctor_id = d.doctor_id
                    JOIN department dept ON d.department_id = dept.department_id
                    ORDER BY a.appointment_date DESC
                    LIMIT ? OFFSET ?
                """;

        int offset = page * pageSize;
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            FullAppointmentReport report = new FullAppointmentReport(
                    rs.getTimestamp("appointment_date").toLocalDateTime(),
                    Status.valueOf(rs.getString("status")),
                    rs.getString("patient_first") + " " + rs.getString("patient_last"),
                    rs.getString("doctor_first") + " " + rs.getString("doctor_last"),
                    rs.getString("department_name"));

            report.setAppointmentId(rs.getInt("appointment_id"));
            return report;
        }, pageSize,offset);


    }

    public List<FullAppointmentReport> getAppointmentsWithoutPrescription() {

        String sql = """
                    SELECT
                        a.appointment_id,
                        a.appointment_date,
                        a.status,
                        p.patient_id,
                        p.first_name||' '|| p.last_name AS patient_name,
                        d.doctor_id,
                        d.first_name||' '||d.last_name AS doctor_name,
                        dept.name AS department_name
                    FROM appointment a
                    JOIN patient p ON a.patient_id = p.patient_id
                    JOIN doctor d ON a.doctor_id = d.doctor_id
                    JOIN department dept ON d.department_id = dept.department_id
                     AND NOT EXISTS (
                        SELECT 1
                        FROM prescription pr
                        WHERE pr.appointment_id = a.appointment_id
                             )
                    ORDER BY a.appointment_date
                """;

        return jdbcTemplate.query(sql, fMapper);

    }

    private final RowMapper<Appointment> mapAppointment = (rs, rowNum) -> {
        Appointment a = new Appointment();
        a.setAppointmentId(rs.getInt("appointment_id"));
        a.setPatientId(rs.getInt("patient_id"));
        a.setDoctorId(rs.getInt("doctor_id"));
        a.setAppointmentDate(rs.getTimestamp("appointment_date").toLocalDateTime());
        a.setStatus(Status.valueOf(rs.getString("status")));
        return a;
    };

    private final RowMapper<FullAppointmentReport> fMapper = (rs, rowNum) -> {
        // Create DTO using the constructor (you can pass nulls initially if needed)
        FullAppointmentReport f = new FullAppointmentReport(
                rs.getTimestamp("appointment_date") != null ? rs.getTimestamp("appointment_date").toLocalDateTime()
                        : null,
                Status.valueOf(rs.getString("status")),
                rs.getString("patient_name"),
                rs.getString("doctor_name"),
                rs.getString("department_name"));

        // Set IDs separately
        f.setAppointmentId(rs.getInt("appointment_id"));
        f.setPatientId(rs.getInt("patient_id"));
        f.setDoctorId(rs.getInt("doctor_id"));

        return f;
    };
}
