package com.hospital.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.hospital.model.dto.PatientInput;
import com.hospital.model.dto.PatientOutput;
import com.hospital.service.PatientService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@RequiredArgsConstructor
@RestController
@RequestMapping("/patient")
public class PatientController {
    private final PatientService patientService;

    @PostMapping()
    public ResponseEntity<PatientOutput> addPatient(@Valid @RequestBody PatientInput p) {
        PatientOutput output = patientService.addPatient(p);
        if (output == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(output);
    }

    @GetMapping("/All")
    public ResponseEntity<List<PatientOutput>> getAllPatients() {
        List<PatientOutput> output = patientService.getAllPatients();
        return ResponseEntity.ok(output);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientOutput> getPatientById(@PathVariable int id) {
        PatientOutput output = patientService.getPatientById(id);
        if (output == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        return ResponseEntity.ok(output);

    }

    @PutMapping("update/{id}")
    public ResponseEntity<Map<String,Object>> updatePatient(@PathVariable int id, @Valid @RequestBody PatientInput input) {
        int success = patientService.updatePatient(id, input);
        if (success==0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
         Map<String, Object> response = new HashMap<>();
    response.put("id", id);
    response.put("firstName", input.getFirstName());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("{id}")
    public int deleteById(@PathVariable int id) {
        return patientService.deletePatient(id);
    }

    // Search patients by last name
    @GetMapping("/search")
    public ResponseEntity<List<PatientOutput>> searchByLastName(@RequestParam String lastName) {
        List<PatientOutput> list = patientService.searchByLastName(lastName);
        return ResponseEntity.ok(list);
    }

    // Sort patients by last name
    @GetMapping("/sorted")
    public ResponseEntity<List<PatientOutput>> sortByLastName() {
        return ResponseEntity.ok(patientService.sortByLastName());
    }

}
