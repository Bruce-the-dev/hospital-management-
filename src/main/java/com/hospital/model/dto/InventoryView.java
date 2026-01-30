package com.hospital.model.dto;

import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(
        name = "InventoryView",
        description = "Represents a summary of a medication in the hospital inventory"
)
public class InventoryView {

    @Schema(
            description = "Unique identifier of the medication",
            example = "301"
    )
    private int medicationId;

    @Schema(
            description = "Name of the medication",
            example = "Paracetamol 500mg"
    )
    private String medicationName;

    @Schema(
            description = "Current quantity available in inventory",
            example = "120"
    )
    private int quantity;

    @Schema(
            description = "Date and time when the inventory record was last updated",
            example = "2026-01-29T16:45:00"
    )
    private LocalDateTime lastUpdated;
}
