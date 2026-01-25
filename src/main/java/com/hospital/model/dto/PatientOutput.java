package com.hospital.model.dto;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
@Schema(description = "Patient data returned by the API")
public class PatientOutput {
    @Schema(description = "Unique identifier of the patient", example = "1")

    private int Id;
    @Schema(description = "Patient's first name", example = "John")
    private String firstName;
    @Schema(description = "Patient's last name", example = "Doe")
    private String lastName;

    private char gender;

    @Schema(description = "Patient's date of birth", example = "2026-01-20")
    private LocalDate dateOfBirth;
    @Schema(description = "Patient's phone number", example = "+250788123456")
    private String phone;
    @Schema(description = "Patient's email address", example = "john.doe@email.com")
    private String email;

}
