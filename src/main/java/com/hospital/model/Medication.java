package com.hospital.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Schema( description = "  Medication ")
public class Medication {

     @Schema(description = "Unique identifier of the patient", example = "1")
    private Integer medicationId;
       @Schema(description = "medication's name", example = "Ascoril")
        @NotBlank(message = "Medication name is required")
    private String name;
       @Schema(description = "Medication's description", example = "Used to treat common colds")
    private String description;

}
