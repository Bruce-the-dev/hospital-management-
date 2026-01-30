package com.hospital.model.dto;

import lombok.Data;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Data
@Schema(
        name = "PrescriptionInput",
        description = "Represents the input payload for creating a prescription for an appointment"
)
public class PrescriptionInput {

    @Schema(
            description = "Identifier of the appointment for which the prescription is created",
            example = "123"
    )
    @NotNull(message = "Appointment ID cannot be null")
    @Positive(message = "Appointment ID must be a positive number")
    private Integer appointmentId;

    @Schema(
            description = "List of medications included in the prescription",
            required = true
    )
    @NotEmpty(message = "Medications list cannot be empty")
    private List<@NotNull MedicationInput> medications;

    @Data
    @Schema(
            name = "MedicationInput",
            description = "Details of a single medication in the prescription"
    )
    public static class MedicationInput {

        @Schema(
                description = "Identifier of the medication",
                example = "301"
        )
        @NotNull(message = "Medication ID cannot be null")
        @Positive(message = "Medication ID must be a positive number")
        private Integer medicationId;

        @Schema(
                description = "Dosage for the medication (e.g., '500mg', '1 tablet twice a day')",
                example = "500mg"
        )
        @NotNull(message = "Dosage cannot be null")
        @NotEmpty(message = "Dosage cannot be empty")
        private String dosage;
    }
}
