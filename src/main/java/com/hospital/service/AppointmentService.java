package com.hospital.service;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.hospital.exception.ResourceNotFoundException;
import com.hospital.model.Appointment;
import com.hospital.model.Status;
import com.hospital.model.dto.AppointmentReport;
import com.hospital.model.dto.FullAppointmentReport;
import com.hospital.repository.AppointmentRepo;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AppointmentService {

    private final AppointmentRepo appointmentDAO;
    private final Map<Integer, Appointment> appointmentCache;

    // ADD
    public Appointment addAppointment(Appointment appointment) {
        Appointment success = appointmentDAO.addAppointment(appointment);
        if (success != null) {
            appointmentCache.put(success.getAppointmentId(), success);
            return success;
        }
        throw new RuntimeException("Couldn't create the appointment");
    }

    // GET BY ID
    public Appointment getAppointmentById(int id) {
        if (appointmentCache.containsKey(id)) {
            return appointmentCache.get(id);
        }

        Appointment a = appointmentDAO.getAppointmentById(id);
        if (a == null) {
            throw new ResourceNotFoundException(
                    "Appointment not found with id " + id
            );
        }

        appointmentCache.put(a.getAppointmentId(), a);
        return a;
    }

    // GET ALL
    public List<Appointment> getAllAppointments() {
        appointmentCache.clear();
        List<Appointment> all = appointmentDAO.getAllAppointments();
        for (Appointment a : all) {
            appointmentCache.put(a.getAppointmentId(), a);
        }
        return all;
    }

    // UPDATE
    public void updateAppointment(Appointment appointment) {
        boolean success = appointmentDAO.updateAppointment(appointment);
        if (!success) {
            throw new ResourceNotFoundException(
                    "Appointment not found with id " + appointment.getAppointmentId()
            );
        }
        appointmentCache.put(appointment.getAppointmentId(), appointment);
    }

    // DELETE
    public void deleteAppointment(int id) {
        boolean success = appointmentDAO.deleteAppointment(id);
        if (!success) {
            throw new ResourceNotFoundException(
                    "Appointment not found with id " + id
            );
        }
        appointmentCache.remove(id);
    }

    // BY PATIENT
    public List<AppointmentReport> getAppointmentsByPatient(int patientId) {
        return appointmentDAO.getAppointmentsByPatient(patientId);
    }

    // BY DOCTOR
    public List<AppointmentReport> getAppointmentsByDoctor(int doctorId) {
        return appointmentDAO.getAppointmentsByDoctor(doctorId);
    }

    // FULL REPORT
    public List<FullAppointmentReport> getFullAppointmentReport(int page, int pageSize) {
        return appointmentDAO.getFullAppointmentReport(page, pageSize);
    }

    // FILTER BY STATUS
    public List<Appointment> searchByStatus(Status status) {
        return getAllAppointments().stream()
                .filter(a -> a.getStatus().equals(status))
                .collect(Collectors.toList());
    }

    // SORT BY DATE
    public List<Appointment> sortByDate() {
        List<Appointment> list = new ArrayList<>(getAllAppointments());
        list.sort(Comparator.comparing(Appointment::getAppointmentDate));
        return list;
    }

    // WITHOUT PRESCRIPTION
    public List<FullAppointmentReport> getAppointmentsWithoutPrescription() {
        return appointmentDAO.getAppointmentsWithoutPrescription();
    }

    // CACHE
    public void clearCache() {
        appointmentCache.clear();
    }
}
