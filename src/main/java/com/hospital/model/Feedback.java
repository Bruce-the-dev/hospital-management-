package com.hospital.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Feedback {
    private int feedbackId;
    private int patientId; // FK
    private int doctorId;  // FK
    private int rating;    // 1–5
    private String comment;

}
