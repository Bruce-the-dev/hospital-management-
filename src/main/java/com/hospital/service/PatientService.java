package com.hospital.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.hospital.model.Patient;
import com.hospital.repository.PatientRepo;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class PatientService {

    private final PatientRepo patientRepo;
    private final Map<Integer, Patient> patientCache;
    private final Map<String, List<Patient>> lastNameCache;

    // Load cache if empty
    private void loadCacheEmpty() {
        if (patientCache.isEmpty()) {
            List<Patient> patients = patientRepo.getAllPatients();
            for (Patient p : patients) {
                patientCache.put(p.getPatientId(), p);
                indexLastName(p);
            }
        }
    }

    private void indexLastName(Patient p) {
        String key = p.getLastName().toLowerCase();
        lastNameCache.computeIfAbsent(key, k -> new ArrayList<>()).add(p);
    }

    public boolean addPatient(Patient patient) {
        boolean success = patientRepo.addPatient(patient);
        if (success) {
            patientCache.put(patient.getPatientId(), patient);
            indexLastName(patient);
        }
        return success;
    }

    public boolean updatePatient(Patient patient) {
        boolean success = patientRepo.updatePatient(patient);
        if (success) {
            patientCache.put(patient.getPatientId(), patient);

            rebuildLastNameCache();
        }
        return success;
    }

    public boolean deletePatient(int id) {
        boolean success = patientRepo.deleteById(id);
        if (success) {
            Patient removed = patientCache.remove(id);
            if (removed != null)
                rebuildLastNameCache();
        }
        return success;
    }

    private void rebuildLastNameCache() {
        lastNameCache.clear();
        for (Patient p : patientCache.values()) {
            indexLastName(p);
        }
    }

    public Patient getPatientById(int id) throws SQLException {
        if (patientCache.containsKey(id))
            return patientCache.get(id);

        Patient patient = patientRepo.getPatient(id);
        if (patient != null) {
            patientCache.put(id, patient);
            indexLastName(patient);
        }
        return patient;
    }

    public List<Patient> getAllPatients() {
        loadCacheEmpty();
        return new ArrayList<>(patientCache.values());
    }

    public List<Patient> searchByLastName(String lastName) {
        loadCacheEmpty();
        if (lastName == null || lastName.isEmpty())
            return new ArrayList<>(patientCache.values());

        String key = lastName.toLowerCase();
        // Exact match from cache
        List<Patient> exact = lastNameCache.getOrDefault(key, Collections.emptyList());

        // Also include partial matches
        List<Patient> partial = patientCache.values().stream()
                .filter(p -> p.getLastName().toLowerCase().contains(key) && !exact.contains(p))
                .toList();

        List<Patient> results = new ArrayList<>(exact);
        results.addAll(partial);
        return results;
    }

    public List<Patient> sortByLastName() {
        loadCacheEmpty();
        return patientCache.values().stream()
                .sorted(Comparator.comparing(Patient::getLastName))
                .collect(Collectors.toList());
    }

}
