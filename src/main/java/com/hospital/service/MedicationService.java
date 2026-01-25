package com.hospital.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.hospital.model.Medication;
import com.hospital.repository.MedicationRepo;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class MedicationService {

    private final MedicationRepo medicationDAO;
    private Map<Integer, Medication> medsCache;

    public void addMedication(String name, String description) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Medication name is required");
        }
        medicationDAO.addMedication(new Medication(0, name.trim(), description));
    }

    public List<Medication> getAllMedications() {
        return medicationDAO.getAllMedications();
    }

    public Medication getMedicationById(int id) {
        return medicationDAO.getMedicationById(id);
    }

    public void deleteMedication(int medicationId) {
        boolean success = medicationDAO.deleteMedication(medicationId);
        if (success) {
            medsCache.remove(medicationId); // invalidate cache
        }
    }

    public void updateMedication(Medication selected) {
        boolean success = medicationDAO.updateMedication(selected);
        if (success) {
            medsCache.put(selected.getMedicationId(), selected); // update cache
        }
    }
}
