package com.hospital.model.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class FullAppointmentReport {

    private int appointmentId;
    private int patientId;
    private int doctorId;
    private final LocalDateTime appointmentDate;
    private final String status;
    private final String patientName;
    private final String doctorName;
    private final String departmentName;

   
}

