package com.hospital.model;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor

public class Prescription {
    private int prescriptionId;
    private int appointmentId;
    private LocalDate issuedDate;
    private String notes;

}
