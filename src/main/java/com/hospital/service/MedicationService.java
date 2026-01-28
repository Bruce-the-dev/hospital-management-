package com.hospital.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hospital.model.Medication;
import com.hospital.repository.MedicationRepo;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class MedicationService {

    private final MedicationRepo medicationDAO;


    public Medication addMedication(String name, String description) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Medication name is required");
        }
        return medicationDAO.addMedication(new Medication(0, name.trim(), description));
    }

    public List<Medication> getAllMedications() {
        return medicationDAO.getAllMedications();
    }

    public Medication getMedicationById(int id) {
        return medicationDAO.getMedicationById(id);
    }

    public int deleteMedication(int medicationId) {
        boolean success = medicationDAO.deleteMedication(medicationId);
return success? medicationId :-1;
    }

    public Medication updateMedication(Medication selected) {
        boolean success = medicationDAO.updateMedication(selected);

        return success? selected: null;
    }
}
