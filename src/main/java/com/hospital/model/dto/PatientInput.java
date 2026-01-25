package com.hospital.model.dto;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data

@Schema(
    description = "Input payload used to create or update a patient"
)
public class PatientInput {

    @NotBlank(message = "First name is required")
    @Schema(
        description = "Patient's first name",
        example = "John"
    )
    private String firstName;
    
    @Schema(
        description = "Patient's last name",
        example = "Doe"
    )
    @NotBlank(message = "Last name is required")
    private String lastName;
    
    @Schema(description = "Patient Gender as a single Character", example = "M")
    private char gender;
    
    @NotNull(message = "Date of birth is required")
    @Past(message = "Date of birth must be in the past")
    @Schema(
        description = "Patient's date of birth",
        example = "1995-06-20"
    )
    private LocalDate dateOfBirth;

    @NotBlank(message = "Phone number is required")
    @Schema(
        description = "Patient's phone number",
        example = "+250788123456"
    )
    private String phone;
    
    @Email(message = "Email must be valid")
    @NotBlank(message = "Email is required")
    @Schema(
        description = "Patient's email address",
        example = "john.doe@email.com"
    )
    private String email;

}