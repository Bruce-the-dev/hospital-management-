package com.hospital.controller;


import com.hospital.model.Department;
import com.hospital.service.DepartmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/department")
public class DepartmentController {
    private final DepartmentService departmentService;


    @PostMapping("add")
    public ResponseEntity<Department> createDepartment(@RequestBody Department dpt) {
        System.out.println(dpt.toString());
        Department saved = departmentService.addDepartment(dpt);
        if (saved == null){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        return ResponseEntity.ok(saved);
    }
    @Operation(summary = "Get all Departments")
    @ApiResponse(responseCode = "200", description = "List of s")
    @GetMapping("/all")
    public ResponseEntity<List<Department>> getAllDepartments() {
        List<Department> output = departmentService.getAllDepartments();
        return ResponseEntity.ok(output);
    }

    @Operation(summary = "Get Departments by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = " found"),
            @ApiResponse(responseCode = "404", description = " not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartmentById(@PathVariable int id) {
         Department output =departmentService.getDepartmentById(id);
        if (output == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(output);

    }
    @Operation(summary = "Update Department by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = " updated"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "404", description = " not found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateDeparment(@PathVariable int id, @RequestBody Department dpt) {
        if (dpt == null || id <=0) {
            return ResponseEntity.badRequest().build();
        }
        dpt.setDepartmentId(id);

    int  updated =departmentService.updateDepartment(dpt);
        if (updated <0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Delete department by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = " deleted"),
            @ApiResponse(responseCode = "404", description = " not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDeparment(@PathVariable int id){

        int output = departmentService.deleteDepartment(id);
        if (output==0){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok("deleted Medicine with id "+id);
    }
}
