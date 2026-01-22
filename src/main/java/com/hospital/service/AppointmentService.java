package com.hospital.service;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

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

    public void addAppointment(Appointment appointment) {
        boolean success = appointmentDAO.addAppointment(appointment);
        if (success) {
            appointmentCache.put(appointment.getAppointmentId(), appointment);
        }
    }

    public Appointment getAppointmentById(int id) {
        if (appointmentCache.containsKey(id)) {
            return appointmentCache.get(id);
        }
        Appointment a = appointmentDAO.getAppointmentById(id);
        if (a != null)
            appointmentCache.put(a.getAppointmentId(), a);
        return a;
    }

    public List<Appointment> getAllAppointments() {
        appointmentCache.clear();
        List<Appointment> all = appointmentDAO.getAllAppointments();
        for (Appointment a : all) {
            appointmentCache.put(a.getAppointmentId(), a);
        }
        return all;
    }

    public void updateAppointment(Appointment appointment) {
        boolean success = appointmentDAO.updateAppointment(appointment);
        if (success) {
            appointmentCache.put(appointment.getAppointmentId(), appointment);
        }
    }

    public void deleteAppointment(int id) {
        boolean success = appointmentDAO.deleteAppointment(id);
        if (success) {
            appointmentCache.remove(id);
        }
    }

    // Appointments for a patient (with doctor name)
    public List<AppointmentReport> getAppointmentsByPatient(int patientId) {
        return appointmentDAO.getAppointmentsByPatient(patientId);
    }

    // Appointments for a doctor (with patient name)
    public List<AppointmentReport> getAppointmentsByDoctor(int doctorId) {
        return appointmentDAO.getAppointmentsByDoctor(doctorId);
    }

    // Full appointment report (patient + doctor + department)
    public List<FullAppointmentReport> getFullAppointmentReport() {
        return appointmentDAO.getFullAppointmentReport();
    }

    public List<Appointment> searchByStatus(Status status) {
        return getAllAppointments().stream()
                .filter(a -> a.getStatus().equals(status))
                .collect(Collectors.toList());
    }

    public List<Appointment> sortByDate() {
        List<Appointment> list = new ArrayList<>(getAllAppointments());
        list.sort(Comparator.comparing(Appointment::getAppointmentDate));
        return list;
    }

    public List<FullAppointmentReport> getAppointmentsWithoutPrescription() {
        return appointmentDAO.getAppointmentsWithoutPrescription();
    }

    public void clearCache() {
        appointmentCache.clear();
    }

}
