package com.hospital.graphql.controllers;

import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.hospital.model.Department;
import com.hospital.service.DepartmentService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class DepartmentGraphQlController {


    private final DepartmentService departmentService;

    @MutationMapping
    public Department createDepartment(
            @Argument String name,
            @Argument String location) {
        if (name == null || location ==null) {
            throw new RuntimeException("Failed to create Department");}

        Department dpt = new Department();
        dpt.setName(name);
        dpt.setLocation(location);

        return departmentService.addDepartment(dpt);
    }

    @MutationMapping
    public Department updateDepartment(
            @Argument int id,
            @Argument String name,
            @Argument String location) {

        Department dpt = new Department();
        dpt.setDepartmentId(id);
        dpt.setName(name);
        dpt.setLocation(location);

        int  updated =departmentService.updateDepartment(dpt);
if (updated>0){
        return dpt;
    }
    return null;
    }

    @MutationMapping
    public Boolean deleteDepartment(@Argument int id) {
        return departmentService.deleteDepartment(id) >= 0;
    }

    @QueryMapping
    public List<Department> allDepartments() {
        List<Department> dpt = departmentService.getAllDepartments();
        dpt.forEach(m -> {
            System.out.println("ID via getter: " + m.getDepartmentId());
        });

        return dpt;
    }

    @QueryMapping
    public Department DepartmentById(@Argument int id) {
        return departmentService.getDepartmentById(id);
    }

}

