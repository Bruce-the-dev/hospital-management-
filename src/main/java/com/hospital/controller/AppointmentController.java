package com.hospital.controller;

import com.hospital.model.Appointment;
import com.hospital.model.Status;
import com.hospital.model.dto.AppointmentReport;
import com.hospital.model.dto.FullAppointmentReport;
import com.hospital.service.AppointmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/appointment")
@Tag(name = "Appointment API", description = "various operations for Appointment including CRUD")
public class AppointmentController {

    private final AppointmentService appointmentService;

    @Operation(
            summary = "Create a new Appointment",
            description = "Creates a new appointment between patient and doctor"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Appointment created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "500", description = "Server error")
    })
    @PostMapping("/add")
    public ResponseEntity<Appointment> addAppointment(@RequestBody Appointment appointment) {
        Appointment saved = appointmentService.addAppointment(appointment);
        return ResponseEntity.ok(saved);
    }

    @Operation(summary = "Get Appointment by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Appointment found"),
            @ApiResponse(responseCode = "404", description = "Appointment not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getById(@PathVariable int id) {
        Appointment output = appointmentService.getAppointmentById(id);
        if (output == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(output);
    }

    // GET ALL
    @Operation(summary = "Get all Appointments")
    @GetMapping
    public ResponseEntity<List<Appointment>> getAll() {
        return ResponseEntity.ok(appointmentService.getAllAppointments());
    }

    // UPDATE
    @Operation(summary = "Update Appointment by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Appointment updated"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "404", description = "Appointment not found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Void> update(
            @PathVariable int id,
            @RequestBody Appointment appointment) {

        if (appointment == null || id <= 0) {
            return ResponseEntity.badRequest().build();
        }

        appointment.setAppointmentId(id);
        appointmentService.updateAppointment(appointment);
        return ResponseEntity.noContent().build();
    }

    // DELETE
    @Operation(summary = "Delete Appointment by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Appointment deleted"),
            @ApiResponse(responseCode = "404", description = "Appointment not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        appointmentService.deleteAppointment(id);
        return ResponseEntity.noContent().build();
    }

    // BY PATIENT
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<AppointmentReport>> getByPatient(@PathVariable int patientId) {
        return ResponseEntity.ok(
                appointmentService.getAppointmentsByPatient(patientId)
        );
    }

    // BY DOCTOR
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<AppointmentReport>> getByDoctor(@PathVariable int doctorId) {
        return ResponseEntity.ok(
                appointmentService.getAppointmentsByDoctor(doctorId)
        );
    }

    // FULL REPORT
    @GetMapping("/report/full")
    public ResponseEntity<List<FullAppointmentReport>> getFullReport(   @RequestParam(defaultValue = "0") int page,
                                                                        @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(
                appointmentService.getFullAppointmentReport(page,size)
        );
    }

    // WITHOUT PRESCRIPTION
    @GetMapping("/without-prescription")
    public ResponseEntity<List<FullAppointmentReport>> getWithoutPrescription() {
        return ResponseEntity.ok(
                appointmentService.getAppointmentsWithoutPrescription()
        );
    }

    // BY STATUS
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Appointment>> getByStatus(@PathVariable Status status) {
        return ResponseEntity.ok(
                appointmentService.searchByStatus(status)
        );
    }
}
