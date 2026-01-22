package com.hospital.model.dto;
import java.time.LocalDateTime;

import com.hospital.model.Status;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class FullAppointmentReport {

    private int appointmentId;
    private int patientId;
    private int doctorId;
    private final LocalDateTime appointmentDate;
    private final Status status;
    private final String patientName;
    private final String doctorName;
    private final String departmentName;

    public FullAppointmentReport(LocalDateTime appointmentDate,
                                 Status status,
                                 String patientName,
                                 String doctorName,
                                 String departmentName) {
        this.appointmentDate = appointmentDate;
        this.status = status;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.departmentName = departmentName;
    }
}


