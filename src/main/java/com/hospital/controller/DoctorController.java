package com.hospital.controller;

import com.hospital.model.Doctor;
import com.hospital.service.DoctorService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/doctor")
public class DoctorController {
    private final DoctorService doctorService;

        @PostMapping("add")
    public ResponseEntity<Doctor> createDoctor(@RequestBody Doctor doc) {
        Doctor saved = doctorService.addDoctor(doc);
        if (saved == null){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        return ResponseEntity.ok(saved);
    }
    @Operation(summary = "Get all Doctors")
    @ApiResponse(responseCode = "200", description = "List of s")
    @GetMapping("/all")
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        List<Doctor> output = doctorService.getAllDoctors();
        return ResponseEntity.ok(output);
    }

    @Operation(summary = "Get Doctors by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = " found"),
            @ApiResponse(responseCode = "404", description = " not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable int id) {
         Doctor output =doctorService.getDoctorById(id);
        if (output == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(output);

    }
    @Operation(summary = "Update Doctor by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = " updated"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "404", description = " not found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateDoctor(@PathVariable int id, @RequestBody Doctor dpt) {
        if (dpt == null || id <=0) {
            return ResponseEntity.badRequest().build();
        }
        dpt.setDoctorId(id);

    int  updated =doctorService.updateDoctor(dpt);
        if (updated ==0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Delete Doctor by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = " deleted"),
            @ApiResponse(responseCode = "404", description = " not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDeparment(@PathVariable int id){

        int output = doctorService.deleteDoctor(id);
        if (output==0){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok("deleted Medicine with id "+id);
    }
}
