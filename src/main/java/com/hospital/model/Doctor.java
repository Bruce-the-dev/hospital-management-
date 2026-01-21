package com.hospital.model;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class Doctor {

private int doctorId;
    private String firstName;
    private String lastName;
    private String specialization;
    private int departmentId;


}