package com.hospital.controller;

import com.hospital.model.Doctor;
import com.hospital.service.DoctorService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/doctor")
@Tag(name = "Doctor Management", description = "APIs for managing Doctors")

public class DoctorController {

    private final DoctorService doctorService;

    @Operation(summary = "Create a new Doctor")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Doctor successfully created"),
            @ApiResponse(responseCode = "500", description = "Internal server error while creating doctor")
    })
    @PostMapping("/add")
    public ResponseEntity<Doctor> createDoctor(@RequestBody Doctor doc) {
        Doctor saved = doctorService.addDoctor(doc);
        if (saved == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        return ResponseEntity.ok(saved);
    }

    @Operation(summary = "Get all Doctors")
    @ApiResponse(responseCode = "200", description = "List of all doctors retrieved successfully")
    @GetMapping("/all")
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        List<Doctor> output = doctorService.getAllDoctors();
        return ResponseEntity.ok(output);
    }

    @Operation(summary = "Get Doctor by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Doctor found"),
            @ApiResponse(responseCode = "404", description = "Doctor not found with the given ID")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable int id) {
        Doctor output = doctorService.getDoctorById(id);
        if (output == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(output);
    }

    @Operation(summary = "Update Doctor by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Doctor updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "404", description = "Doctor not found with the given ID")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateDoctor(@PathVariable int id, @RequestBody Doctor doc) {
        if (doc == null || id <= 0) {
            return ResponseEntity.badRequest().build();
        }
        doc.setDoctorId(id);
        int updated = doctorService.updateDoctor(doc);
        if (updated == 0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Delete Doctor by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Doctor deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Doctor not found with the given ID")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDoctor(@PathVariable int id) {
        int output = doctorService.deleteDoctor(id);
        if (output == 0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok("Deleted Doctor with id " + id);
    }
}
