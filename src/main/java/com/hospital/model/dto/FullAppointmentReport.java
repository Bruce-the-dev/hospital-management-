package com.hospital.model.dto;

import java.time.LocalDateTime;

import com.hospital.model.Status;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
@Schema(
        name = "FullAppointmentReport",
        description = "Detailed report containing full information about an appointment, patient, doctor, and department"
)
public class FullAppointmentReport {

    @Schema(
            description = "Unique identifier of the appointment",
            example = "456"
    )
    private int appointmentId;

    @Schema(
            description = "Unique identifier of the patient",
            example = "101"
    )
    private int patientId;

    @Schema(
            description = "Unique identifier of the doctor",
            example = "55"
    )
    private int doctorId;

    @Schema(
            description = "Date and time when the appointment is scheduled",
            example = "2026-03-01T14:00:00"
    )
    private final LocalDateTime appointmentDate;

    @Schema(
            description = "Current status of the appointment",
            example = "COMPLETED"
    )
    private final Status status;

    @Schema(
            description = "Full name of the patient",
            example = "Jane Doe"
    )
    private final String patientName;

    @Schema(
            description = "Full name of the doctor",
            example = "Dr. Emily Carter"
    )
    private final String doctorName;

    @Schema(
            description = "Name of the department handling the appointment",
            example = "Cardiology"
    )
    private final String departmentName;

    public FullAppointmentReport(
            LocalDateTime appointmentDate,
            Status status,
            String patientName,
            String doctorName,
            String departmentName) {
        this.appointmentDate = appointmentDate;
        this.status = status;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.departmentName = departmentName;
    }
}
