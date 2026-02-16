package com.hospital.graphql.controllers;

import com.hospital.model.Appointment;
import com.hospital.model.Status;
import com.hospital.model.dto.AppointmentReport;
import com.hospital.model.dto.FullAppointmentReport;
import com.hospital.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class AppointmentGraphQLController {

    private final AppointmentService appointmentService;


    @QueryMapping
    public Appointment appointmentById(@Argument int id) {
        return appointmentService.getAppointmentById(id);
    }

    @QueryMapping
    public List<Appointment> allAppointments() {
        return appointmentService.getAllAppointments();
    }

    @QueryMapping
    public List<AppointmentReport> appointmentsByPatient(@Argument int patientId) {
        return appointmentService.getAppointmentsByPatient(patientId);
    }

    @QueryMapping
    public List<AppointmentReport> appointmentsByDoctor(@Argument int doctorId) {
        return appointmentService.getAppointmentsByDoctor(doctorId);
    }

    @QueryMapping
    public List<FullAppointmentReport> fullAppointmentReport(@Argument int page, @Argument int pageSize) {
        return appointmentService.getFullAppointmentReport(page, pageSize);
    }

    @QueryMapping
    public List<FullAppointmentReport> appointmentsWithoutPrescription() {
        return appointmentService.getAppointmentsWithoutPrescription();
    }

    @QueryMapping
    public List<Appointment> appointmentsByStatus(@Argument Status status) {
        return appointmentService.searchByStatus(status);
    }

    @MutationMapping
    public Appointment addAppointment(
            @Argument String appointmentDate,
            @Argument Status status) {

        Appointment a = new Appointment();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime dateTime = LocalDateTime.parse(appointmentDate, formatter);

        a.setAppointmentDate(dateTime);
        a.setStatus(status);

        return appointmentService.addAppointment(a);
    }

    @MutationMapping
    public Boolean updateAppointment(
            @Argument int id,
            @Argument String appointmentDate,
            @Argument Status status) {

        Appointment a = new Appointment();
        a.setAppointmentId(id);
        a.setAppointmentDate(LocalDateTime.parse(appointmentDate, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
        a.setStatus(status);

        appointmentService.updateAppointment(a);
        return true;
    }

    @MutationMapping
    public Boolean deleteAppointment(@Argument int id) {
        appointmentService.deleteAppointment(id);
        return true;
    }
}
