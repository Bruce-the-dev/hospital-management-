package com.hospital.model.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;

@AllArgsConstructor

public class AppointmentReport {

    private final int appointmentId;
    private final LocalDateTime appointmentDate;
    private final String status;
    private final String relatedPersonName;

    
}


