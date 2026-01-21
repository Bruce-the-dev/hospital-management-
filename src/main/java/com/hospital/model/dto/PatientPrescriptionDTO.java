package com.hospital.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class PatientPrescriptionDTO {
    private String patientName;
    private int totalPrescriptions;

}
