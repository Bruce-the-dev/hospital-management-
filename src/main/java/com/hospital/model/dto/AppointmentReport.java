package com.hospital.model.dto;

import java.time.LocalDateTime;

import com.hospital.model.Status;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(
        name = "AppointmentReport",
        description = "DTO representing a summarized report of an appointment"
)
public class AppointmentReport {

    @Schema(
            description = "Unique identifier of the appointment",
            example = "123"
    )
    private final int appointmentId;

    @Schema(
            description = "Date and time when the appointment is scheduled",
            example = "2026-02-15T10:30:00"
    )
    private final LocalDateTime appointmentDate;

    @Schema(
            description = "Current status of the appointment",
            example = "CONFIRMED"
    )
    private final Status status;

    @Schema(
            description = "Name of the related person (doctor or patient)",
            example = "Dr. John Smith"
    )
    private final String relatedPersonName;
}
