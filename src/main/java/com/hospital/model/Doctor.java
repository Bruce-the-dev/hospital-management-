package com.hospital.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Doctor {

private int doctorId;
    private String firstName;
    private String lastName;
    private String specialization;
    private int departmentId;

}