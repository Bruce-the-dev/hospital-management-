package com.hospital.graphql.controllers;


import com.hospital.model.Doctor;
import com.hospital.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class DoctorGraphQlController {

private final DoctorService doctorService;

    @MutationMapping
    public Doctor createDoctor(
            @Argument Doctor doc) {
        if (doc == null) {
            throw new RuntimeException("Failed to create Doctor");}


        return doctorService.addDoctor(doc);
    }

    @MutationMapping
    public Doctor updateDoctor(
            @Argument int id,
            @Argument Doctor doc) {

        doc.setDoctorId(id);

        int  updated =doctorService.updateDoctor(doc);
        if (updated>0){
            return doc;
        }
        return null;
    }

    @MutationMapping
    public Boolean deleteDoctor(@Argument int id) {
        return doctorService.deleteDoctor(id) >= 0;
    }

    @QueryMapping
    public List<Doctor> allDoctors() {
        List<Doctor> doc = doctorService.getAllDoctors();
        doc.forEach(m -> {
            System.out.println("ID via getter: " + m.getDoctorId());
        });

        return doc;
    }

    @QueryMapping
    public Doctor DoctorsById(@Argument int id) {
        return doctorService.getDoctorById(id);
    }

}
