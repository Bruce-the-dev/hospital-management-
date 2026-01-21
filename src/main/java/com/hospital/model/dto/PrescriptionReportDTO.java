package com.hospital.model.dto;


import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class PrescriptionReportDTO {

    private int prescriptionId;
    private int appointmentId;
    private String patientName;
    private String doctorName;
    private String medicationName;
    private String dosage;
    private LocalDate issuedDate;

}

