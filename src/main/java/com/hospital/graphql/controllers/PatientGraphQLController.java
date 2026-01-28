package com.hospital.graphql.controllers;

import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.hospital.model.dto.PatientInput;
import com.hospital.model.dto.PatientOutput;
import com.hospital.service.PatientService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class PatientGraphQLController {

    private final PatientService patientService;

    @QueryMapping
    public PatientOutput patientById(@Argument int id) {
        return patientService.getPatientById(id);
    }

    @QueryMapping
    public List<PatientOutput> patients() {
        return patientService.getAllPatients();
    }

    @QueryMapping
    public List<PatientOutput> searchPatientsByLastName(@Argument String lastName) {
        return patientService.searchByLastName(lastName);
    }

    @MutationMapping
    public PatientOutput createPatient(@Argument PatientInput input) {
        return patientService.addPatient(input);
    }

    @MutationMapping
    public int deletePatient(@Argument int id) {
        return patientService.deletePatient(id);
    }
    @MutationMapping
    public PatientOutput updatePatient(@Argument int id, @Argument PatientInput input) {
        return patientService.updatePatient(id, input);
    }

}
