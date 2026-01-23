package com.hospital.model.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class PatientOutput {
    private int Id;
    private String firstName;
    private String lastName;
    private char gender;
    private LocalDate dateOfBirth;
    private String phone;
    private String email;

}
