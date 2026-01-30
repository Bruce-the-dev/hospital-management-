package com.hospital.model.dto;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(
        name = "PrescriptionReportDTO",
        description = "Detailed report of a prescription, including patient, doctor, medication, dosage, and issue date"
)
public class PrescriptionReportDTO {

    @Schema(
            description = "Unique identifier of the prescription",
            example = "501"
    )
    private int prescriptionId;

    @Schema(
            description = "Identifier of the related appointment",
            example = "123"
    )
    private int appointmentId;

    @Schema(
            description = "Full name of the patient",
            example = "Jane Doe"
    )
    private String patientName;

    @Schema(
            description = "Full name of the doctor who issued the prescription",
            example = "Dr. Emily Carter"
    )
    private String doctorName;

    @Schema(
            description = "Name of the prescribed medication",
            example = "Paracetamol 500mg"
    )
    private String medicationName;

    @Schema(
            description = "Dosage instructions for the medication",
            example = "500mg twice daily"
    )
    private String dosage;

    @Schema(
            description = "Date when the prescription was issued",
            example = "2026-01-30"
    )
    private LocalDate issuedDate;
}
