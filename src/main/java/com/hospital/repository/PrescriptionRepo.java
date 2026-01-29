package com.hospital.repository;

import java.sql.*;
import java.util.List;
import java.util.Objects;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.hospital.model.Prescription;
import com.hospital.model.dto.PrescriptionReportDTO;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class PrescriptionRepo {

    private final JdbcTemplate jdbcTemplate;
    KeyHolder keyHolder = new GeneratedKeyHolder();

    public Prescription addPrescription(Prescription p) {
        String sql = "INSERT INTO Prescription(appointment_id, issued_date, notes) VALUES (?, ?, ?)";

        int rowsAffected = jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, p.getAppointmentId());
            ps.setDate(2, Date.valueOf(p.getIssuedDate()));
            ps.setString(3, p.getNotes());

            return ps;
        }, keyHolder);
        if (rowsAffected > 0) {
            p.setPrescriptionId(Objects.requireNonNull(keyHolder.getKey()).intValue());
            return p;
        }
        return null;
    }

    public Prescription getByAppointmentId(int appointmentId) {
        String sql = "SELECT prescription_id, appointment_id, issued_date, notes FROM prescription WHERE appointment_id = ?";

    try{    return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            Prescription prescription = new Prescription();
            prescription.setPrescriptionId(rs.getInt("prescription_id"));
            prescription.setAppointmentId(rs.getInt("appointment_id"));
            prescription.setIssuedDate(rs.getDate("issued_date").toLocalDate());
            prescription.setNotes(rs.getString("notes"));
            return prescription;
        }, appointmentId);
    } catch (EmptyResultDataAccessException e) {
        return null; // Return null if no result is found
    }
    }

    // Get all prescription reports (joins with patient, doctor, medications)
    public List<PrescriptionReportDTO> getAllPrescriptionReports() {
        String sql = """
                SELECT
                    p.prescription_id,
                    a.appointment_id,
                    pat.first_name || ' ' || pat.last_name AS patient_name,
                    d.first_name || ' ' || d.last_name AS doctor_name,
                    m.name AS medication_name,
                    pm.dosage,
                    p.issued_date
                FROM prescription p
                JOIN appointment a ON p.appointment_id = a.appointment_id
                JOIN patient pat ON a.patient_id = pat.patient_id
                JOIN doctor d ON a.doctor_id = d.doctor_id
                JOIN prescription_medication pm ON p.prescription_id = pm.prescription_id
                JOIN medication m ON pm.medication_id = m.medication_id
                ORDER BY p.issued_date DESC
                """;

  return jdbcTemplate.query(sql, (rs, rowNum) -> {
        PrescriptionReportDTO dto = new PrescriptionReportDTO();
        dto.setPrescriptionId(rs.getInt("prescription_id"));
        dto.setAppointmentId(rs.getInt("appointment_id"));
        dto.setPatientName(rs.getString("patient_name"));
        dto.setDoctorName(rs.getString("doctor_name"));
        dto.setMedicationName(rs.getString("medication_name"));
        dto.setDosage(rs.getString("dosage"));

        java.sql.Date issuedDate = rs.getDate("issued_date");
        dto.setIssuedDate(issuedDate != null ? issuedDate.toLocalDate() : null);

        return dto;
    });

    }

    // Get reports filtered by patient
    public List<PrescriptionReportDTO> getReportsByPatient(int patientId) {
        String sql = """
                SELECT
                    p.prescription_id,
                    a.appointment_id,
                    pat.first_name || ' ' || pat.last_name AS patient_name,
                    d.first_name || ' ' || d.last_name AS doctor_name,
                    m.name AS medication_name,
                    pm.dosage,
                    p.issued_date
                FROM prescription p
                JOIN appointment a ON p.appointment_id = a.appointment_id
                JOIN patient pat ON a.patient_id = pat.patient_id
                JOIN doctor d ON a.doctor_id = d.doctor_id
                JOIN prescription_medication pm ON p.prescription_id = pm.prescription_id
                JOIN medication m ON pm.medication_id = m.medication_id
                WHERE pat.patient_id = ?
                ORDER BY p.issued_date DESC
                """;

   return jdbcTemplate.query(sql, (rs, rowNum) -> {
        PrescriptionReportDTO dto = new PrescriptionReportDTO();
        dto.setPrescriptionId(rs.getInt("prescription_id"));
        dto.setAppointmentId(rs.getInt("appointment_id"));
        dto.setPatientName(rs.getString("patient_name"));
        dto.setDoctorName(rs.getString("doctor_name"));
        dto.setMedicationName(rs.getString("medication_name"));
        dto.setDosage(rs.getString("dosage"));

        Date issuedDate = rs.getDate("issued_date");
        dto.setIssuedDate(issuedDate != null ? issuedDate.toLocalDate() : null);

        return dto;
    }, patientId);
}
            


    // Get reports filtered by doctor
    public List<PrescriptionReportDTO> getReportsByDoctor(int doctorId) {
        String sql = """
                SELECT
                    p.prescription_id,
                    a.appointment_id,
                    pat.first_name || ' ' || pat.last_name AS patient_name,
                    d.first_name || ' ' || d.last_name AS doctor_name,
                    m.name AS medication_name,
                    pm.dosage,
                    p.issued_date
                FROM prescription p
                JOIN appointment a ON p.appointment_id = a.appointment_id
                JOIN patient pat ON a.patient_id = pat.patient_id
                JOIN doctor d ON a.doctor_id = d.doctor_id
                JOIN prescription_medication pm ON p.prescription_id = pm.prescription_id
                JOIN medication m ON pm.medication_id = m.medication_id
                WHERE d.doctor_id = ?
                ORDER BY p.issued_date DESC
                """;

          return jdbcTemplate.query(sql, (rs, rowNum) -> {
        PrescriptionReportDTO dto = new PrescriptionReportDTO();
        dto.setPrescriptionId(rs.getInt("prescription_id"));
        dto.setAppointmentId(rs.getInt("appointment_id"));
        dto.setPatientName(rs.getString("patient_name"));
        dto.setDoctorName(rs.getString("doctor_name"));
        dto.setMedicationName(rs.getString("medication_name"));
        dto.setDosage(rs.getString("dosage"));

        Date issuedDate = rs.getDate("issued_date");
        dto.setIssuedDate(issuedDate != null ? issuedDate.toLocalDate() : null);

        return dto;
    }, doctorId);

    }

    public int deletePrescription(int prescriptionId) {
        String sql = "DELETE FROM prescription WHERE prescription_id = ?";
        int rowsAffected= jdbcTemplate.update(sql, prescriptionId);
return rowsAffected;
    }
    // Update prescription details (e.g., issuedDate or appointmentId)
    public int updatePrescription(Prescription prescription) {
        String sql = "UPDATE prescription SET appointment_id = ?, issued_date = ? WHERE prescription_id=?";
        return jdbcTemplate.update(
                sql,
                prescription.getAppointmentId(),
                java.sql.Date.valueOf(prescription.getIssuedDate()),
                prescription.getPrescriptionId());
    }

    }

