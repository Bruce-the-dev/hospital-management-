package com.hospital.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.model.Medication;
import com.hospital.service.MedicationService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.List;


@RestController
@RequestMapping ("/medicine")
@RequiredArgsConstructor
@Tag(name = "Medication API", description = "CRUD operations for medications")
public class MedicationController {
private final MedicationService medicationService;

    @Operation(
            summary = "Create a new medication",
            description = "Adds a new medication with name and description"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Medication created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "500", description = "Server error")
    })
@PostMapping("add")
public ResponseEntity<Medication> createMedicine(@RequestBody Medication meds) {
    System.out.println(meds.toString());
    if(meds == null || meds.getName() == null || meds.getDescription() == null){
        return ResponseEntity.badRequest().build();
    }

    Medication savedMedication = medicationService.addMedication(meds.getName(), meds.getDescription());
    if (savedMedication == null){
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }
    return ResponseEntity.ok(savedMedication);
}
@Operation(summary = "Get all medications")
@ApiResponse(responseCode = "200", description = "List of medications")
@GetMapping("/all")
public ResponseEntity<List<Medication>> getAllMedications() {
    List<Medication> output = medicationService.getAllMedications();
    return ResponseEntity.ok(output);
}

@Operation(summary = "Get medication by ID")
@ApiResponses({
    @ApiResponse(responseCode = "200", description = "Medication found"),
    @ApiResponse(responseCode = "404", description = "Medication not found")
})
@GetMapping("/{id}")
public ResponseEntity<Medication> getmedicationById(@PathVariable int id) {
    Medication output = medicationService.getMedicationById(id);
    if (output == null) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
    return ResponseEntity.ok(output);

}
@Operation(summary = "Update medication by ID")
@ApiResponses({
    @ApiResponse(responseCode = "200", description = "Medication updated"),
    @ApiResponse(responseCode = "400", description = "Invalid input"),
    @ApiResponse(responseCode = "404", description = "Medication not found")
})
@PutMapping("/{id}")
public ResponseEntity<Medication> updateMedication(@PathVariable int id, @RequestBody Medication meds) {
    if (meds == null || id <=0) {
        return ResponseEntity.badRequest().build();
    }
     meds.setMedicationId(id);

    Medication updatedMedication =medicationService.updateMedication(meds);
    if (updatedMedication == null) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
    
    return ResponseEntity.noContent().build();
}

@Operation(summary = "Delete medication by ID")
@ApiResponses({
    @ApiResponse(responseCode = "204", description = "Medication deleted"),
    @ApiResponse(responseCode = "404", description = "Medication not found")
})
@DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMedication(@PathVariable int id){

    int output = medicationService.deleteMedication(id);
    if (output<0){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
    return ResponseEntity.ok("deleted Medicine with id "+id);
}


}
