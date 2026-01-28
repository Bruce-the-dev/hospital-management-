package com.hospital.graphql.controllers;

import java.util.List;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import com.hospital.model.Medication;
import com.hospital.service.MedicationService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class MedicationGraphqlController {

    private final MedicationService medicationService;

    @MutationMapping
    public Medication createMedication(
            @Argument Medication meds) {
        if (meds == null) {
            throw new RuntimeException("Failed to create medication");}


        return medicationService.addMedication(meds.getName(), meds.getDescription());
    }

    @MutationMapping
    public Medication updateMedication(
            @Argument int id,
            @Argument String name,
            @Argument String description) {

        Medication meds = new Medication();
        meds.setMedicationId(id);
        meds.setName(name);
        meds.setDescription(description);

        return medicationService.updateMedication(meds);
    }

    @MutationMapping
    public Boolean deleteMedication(@Argument int id) {
        return medicationService.deleteMedication(id) >= 0;
    }

    @QueryMapping
    public List<Medication> allMedications() {
        List<Medication> meds = medicationService.getAllMedications();
        meds.forEach(m -> {
            System.out.println("ID via getter: " + m.getMedicationId());
        });

        return meds;
    }

    @QueryMapping
    public Medication medicationById(@Argument int id) {
        return medicationService.getMedicationById(id);
    }
}
