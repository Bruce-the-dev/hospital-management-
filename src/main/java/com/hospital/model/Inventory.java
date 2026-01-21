package com.hospital.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class Inventory {
    private int medicationId; // FK
    private int quantity;
    private LocalDateTime lastUpdated;



}
