package com.hospital.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.model.Patient;
import com.hospital.service.PatientService;

import lombok.AllArgsConstructor;

import java.sql.SQLException;
import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@AllArgsConstructor
@RestController
@RequestMapping("/patient")
public class PatientController {
    private final PatientService patientService;

    @PostMapping("/add")
    public String addPatient(@RequestBody Patient p) {
        boolean success = patientService.addPatient(p);
        if (success)
            return "Saved" + p.getFirstName() + " " + p.getLastName();
        return "not saved";
    }

    @GetMapping("/getAll")
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }

    @GetMapping("/get/{id}")
    public Patient getMethodName(@PathVariable int id) throws SQLException {
        return patientService.getPatientById(id);
    }

    @PutMapping("update/{id}")
    public boolean updatePatient(@PathVariable int id, @RequestBody Patient patient) {
        patient.setPatientId(id);
        return patientService.updatePatient(patient);
    }

    @DeleteMapping("{id}")
    public boolean deleteById(@PathVariable int id){
        return patientService.deletePatient(id);
    }

     // Search patients by last name
    @GetMapping("/search")
    public List<Patient> searchByLastName(@RequestParam String lastName) {
        return patientService.searchByLastName(lastName);
    }

    // Sort patients by last name
    @GetMapping("/sorted")
    public List<Patient> sortByLastName() {
        return patientService.sortByLastName();
    }


}
