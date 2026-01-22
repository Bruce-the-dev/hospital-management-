package com.hospital.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Appointment {
    private int appointmentId;
    private int patientId; // FK
    private int doctorId; // FK
    private LocalDateTime appointmentDate;
    private Status status;
}
