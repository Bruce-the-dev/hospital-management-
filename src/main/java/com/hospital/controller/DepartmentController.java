package com.hospital.controller;

import com.hospital.model.Department;
import com.hospital.service.DepartmentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/department")
@Tag(name = "Department Rest Endpoint", description = "Operations for Department model")

public class DepartmentController {

    private final DepartmentService departmentService;

    @Operation(summary = "Create a new Department")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Department successfully created"),
            @ApiResponse(responseCode = "500", description = "Internal server error while creating department")
    })
    @PostMapping("/add")
    public ResponseEntity<Department> createDepartment(@RequestBody Department dpt) {
        Department saved = departmentService.addDepartment(dpt);
        if (saved == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        return ResponseEntity.ok(saved);
    }

    @Operation(summary = "Get all Departments")
    @ApiResponse(responseCode = "200", description = "List of all departments retrieved successfully")
    @GetMapping("/all")
    public ResponseEntity<List<Department>> getAllDepartments() {
        List<Department> output = departmentService.getAllDepartments();
        return ResponseEntity.ok(output);
    }

    @Operation(summary = "Get Department by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Department found"),
            @ApiResponse(responseCode = "404", description = "Department not found with the given ID")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartmentById(@PathVariable int id) {
        Department output = departmentService.getDepartmentById(id);
        if (output == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(output);
    }

    @Operation(summary = "Update Department by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Department updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "404", description = "Department not found with the given ID")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateDepartment(@PathVariable int id, @RequestBody Department dpt) {
        if (dpt == null || id <= 0) {
            return ResponseEntity.badRequest().build();
        }
        dpt.setDepartmentId(id);

        int updated = departmentService.updateDepartment(dpt);
        if (updated <= 0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Delete Department by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Department deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Department not found with the given ID")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDepartment(@PathVariable int id) {
        int output = departmentService.deleteDepartment(id);
        if (output == 0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok("Deleted Department with id " + id);
    }
}
