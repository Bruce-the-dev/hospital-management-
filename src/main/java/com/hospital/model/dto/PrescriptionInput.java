package com.hospital.model.dto;

import lombok.Data;
import java.util.List;

@Data
public class PrescriptionInput {
    private int appointmentId;
    private List<MedicationInput> medications;

    @Data
    public static class MedicationInput {
        private int medicationId;
        private String dosage; // Can be a string or integer
    }
}
