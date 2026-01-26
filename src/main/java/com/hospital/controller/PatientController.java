package com.hospital.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.hospital.model.dto.PatientInput;
import com.hospital.model.dto.PatientOutput;
import com.hospital.service.PatientService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Patients", description = "Operations related to patients")
public class PatientController {
    private final PatientService patientService;

    @PostMapping()
    @Operation(summary = "Add a new patient", description = "Creates a new patient and stores it in the database")
    @ApiResponse(responseCode = "201", description = "Patient created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid input")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<PatientOutput> addPatient(@Valid @RequestBody PatientInput p) {
        PatientOutput output = patientService.addPatient(p);
        if (output == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(output);
    }

    @Operation(summary = "Get all patients", description = "Retrieves a list of all registered patients")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Patients retrieved successfully")
    })

    @GetMapping("/All")
    public ResponseEntity<List<PatientOutput>> getAllPatients() {
        List<PatientOutput> output = patientService.getAllPatients();
        return ResponseEntity.ok(output);
    }

    @Operation(summary = "Get patient by ID", description = "Retrieves a single patient using their unique ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Patient found"),
            @ApiResponse(responseCode = "404", description = "Patient not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<PatientOutput> getPatientById(@PathVariable int id) {
        PatientOutput output = patientService.getPatientById(id);
        if (output == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        return ResponseEntity.ok(output);

    }

    @Operation(summary = "Update patient details", description = "Updates an existing patient's information")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Patient updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid patient input"),
            @ApiResponse(responseCode = "404", description = "Patient not found")
    })
    @PutMapping("update/{id}")
    public ResponseEntity<Map<String, Object>> updatePatient(@PathVariable int id,
            @Valid @RequestBody PatientInput input) {
        PatientOutput success = patientService.updatePatient(id, input);
        if (success == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        Map<String, Object> response = new HashMap<>();
        response.put("id", id);
        response.put("firstName", success.getFirstName());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete patient", description = "Removes a patient from the system")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Patient deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Patient not found")
    })
    @DeleteMapping("{id}")
    public int deleteById(@PathVariable int id) {
        return patientService.deletePatient(id);
    }

    @Operation(summary = "Search for user", description = "Search for multiple patients using their last name")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Retrieved a List of patients"),
            @ApiResponse(responseCode = "404", description = "No Patients found")
    })
    @GetMapping("/search")
    public ResponseEntity<List<PatientOutput>> searchByLastName(@RequestParam String lastName) {
       
    if (lastName == null || lastName.trim().isEmpty()) {
              return ResponseEntity.badRequest().build();
        }
        List<PatientOutput> list = patientService.searchByLastName(lastName.trim());
        return ResponseEntity.ok(list);
    }

    // Sort patients by last name

    @Operation(summary = "Get all patients sorted by last name", description = "Retrieves a list of all registered patients sorted by lastName")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Patients retrieved and sorted successfully")
    })

    @GetMapping("/sorted")
    public ResponseEntity<List<PatientOutput>> sortByLastName() {
        return ResponseEntity.ok(patientService.sortByLastName());
    }
}
