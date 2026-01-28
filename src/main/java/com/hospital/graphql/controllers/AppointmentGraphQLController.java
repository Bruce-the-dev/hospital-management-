package com.hospital.graphql;

import com.hospital.model.Appointment;
import com.hospital.model.Status;
import com.hospital.model.dto.AppointmentInput;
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

    // -------- QUERIES --------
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
    public List<FullAppointmentReport> fullAppointmentReport() {
        return appointmentService.getFullAppointmentReport();
    }

    @QueryMapping
    public List<FullAppointmentReport> appointmentsWithoutPrescription() {
        return appointmentService.getAppointmentsWithoutPrescription();
    }

    @QueryMapping
    public List<Appointment> appointmentsByStatus(@Argument Status status) {
        return appointmentService.searchByStatus(status);
    }

    // -------- MUTATIONS --------
    @MutationMapping
    public Appointment addAppointment(@Argument AppointmentInput appointment) {
        Appointment a = new Appointment();
        a.setAppointmentDate(LocalDateTime.parse(appointment.getAppointmentDate(),DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
        a.setStatus(appointment.getStatus());
        return appointmentService.addAppointment(a);
    }

    @MutationMapping
    public Boolean updateAppointment(@Argument int id, @Argument AppointmentInput appointment) {
        Appointment a = new Appointment();
        a.setAppointmentId(id);
        a.setAppointmentDate(LocalDateTime.parse(appointment.getAppointmentDate(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
        a.setStatus(appointment.getStatus());
        appointmentService.updateAppointment(a);
        return true;
    }

    @MutationMapping
    public Boolean deleteAppointment(@Argument int id) {
        appointmentService.deleteAppointment(id);
        return true;
    }
}
