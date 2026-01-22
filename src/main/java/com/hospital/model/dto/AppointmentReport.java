package com.hospital.model.dto;

import java.time.LocalDateTime;

import com.hospital.model.Status;

import lombok.Data;

@Data
public class AppointmentReport {

    
    private final int appointmentId;
    private final LocalDateTime appointmentDate;
    private final Status status;
    private final String relatedPersonName;

     public AppointmentReport(int appointmentId,
                             LocalDateTime appointmentDate,
                             Status status,
                             String relatedPersonName) {
        this.appointmentId = appointmentId;
        this.appointmentDate = appointmentDate;
        this.status = status;
        this.relatedPersonName = relatedPersonName;
    }
}


