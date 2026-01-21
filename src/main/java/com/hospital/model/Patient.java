package com.hospital.model;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Patient {
    private int patientId;
    private String firstName;
    private String lastName;
    private char gender;
    private LocalDate dateOfBirth;
    private String phone;
    private String email;
    
}
