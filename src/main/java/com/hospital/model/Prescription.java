package com.hospital.model;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Prescription {
    private int prescriptionId;
    private int appointmentId;
    private LocalDate issuedDate;
    private String notes;

}
