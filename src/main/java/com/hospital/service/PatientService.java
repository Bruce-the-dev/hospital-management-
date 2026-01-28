package com.hospital.service;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import java.util.stream.Collectors;

import com.hospital.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import com.hospital.model.Patient;
import com.hospital.model.dto.PatientInput;
import com.hospital.model.dto.PatientOutput;
import com.hospital.repository.PatientRepo;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class PatientService {

    private final PatientRepo patientRepo;

    public PatientOutput addPatient(PatientInput input) {
        Patient p = new Patient();
        mapToModel(input,p);
        System.out.println("Before insert: " + p);
        System.out.println("firstName bytes: " + Arrays.toString(p.getFirstName().getBytes(StandardCharsets.UTF_8)));
        System.out.println("lastName bytes: " + Arrays.toString(p.getLastName().getBytes(StandardCharsets.UTF_8)));
        // repeat for other string fields

        boolean success = patientRepo.addPatient(p);
        if (!success) {
            return null;
        }
        return mapToResponse(p);
    }

    public PatientOutput updatePatient(int id, PatientInput input) {
  Patient patient = patientRepo.getPatient(id);
if (patient == null) {
    throw new ResourceNotFoundException("Patient not found with id " + id);
}
mapToModel(input,patient);

        boolean success = patientRepo.updatePatient(patient);
        if (!success) {
            throw new ResourceNotFoundException("Patient not found with id " + id);
        }
        return mapToResponse(patient);
    }

    public int deletePatient(int id) {
        boolean success = patientRepo.deleteById(id);
        if (!success) {
            throw new ResourceNotFoundException("Patient not found with id " + id);
        }
        return id;
    }

    public PatientOutput getPatientById(int id) {
        Patient patient = patientRepo.getPatient(id);
        if (patient == null)
            throw new ResourceNotFoundException("Patient not found with id " + id);
        return mapToResponse(patient);
    }

    public List<PatientOutput> getAllPatients() {
        List<Patient> patients = patientRepo.getAllPatients();
        return patients.stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public List<PatientOutput> searchByLastName(String lastName) {

        List<Patient> patients = patientRepo.getAllPatients();

        if (lastName == null || lastName.isEmpty()) {
            return patients.stream().map(this::mapToResponse).toList();
        }
        String key = lastName.toLowerCase();
        return patients.stream()
                .filter(p -> p.getLastName().equalsIgnoreCase(key) || p.getLastName().toLowerCase().contains(key))
                .distinct().map(this::mapToResponse).toList();
    }

    public List<PatientOutput> sortByLastName() {
        return patientRepo.getAllPatients().stream()
                .sorted(Comparator.comparing(Patient::getLastName)).map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private Patient mapToModel(PatientInput dto,Patient patient) {
     if (dto.getFirstName() != null) patient.setFirstName(dto.getFirstName());
    if (dto.getLastName() != null) patient.setLastName(dto.getLastName());
    if (dto.getEmail() != null) patient.setEmail(dto.getEmail());
    if (dto.getPhone() != null) patient.setPhone(dto.getPhone());
    if (dto.getDateOfBirth() != null) patient.setDateOfBirth(dto.getDateOfBirth());
    if (dto.getGender() != ' ') patient.setGender(dto.getGender());
        return patient;
    }

    private PatientOutput mapToResponse(Patient patient) {
        PatientOutput dto = new PatientOutput();
        dto.setId(patient.getPatientId());
        dto.setFirstName(patient.getFirstName());
        dto.setLastName(patient.getLastName());
        dto.setGender(patient.getGender());
        dto.setEmail(patient.getEmail());
        dto.setPhone(patient.getPhone());
        dto.setDateOfBirth(patient.getDateOfBirth());
        return dto;
    }
}
