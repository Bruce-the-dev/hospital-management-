package com.hospital.controller;

import com.hospital.model.Inventory;
import com.hospital.model.dto.InventoryView;
import com.hospital.service.InventoryService;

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
@RequestMapping("/inventory")
@Tag(name = "Inventory Mgt Endpoint", description = " operations for inventory")

public class InventoryController {

    private final InventoryService inventoryService;

    @Operation(summary = "Add new stock to inventory")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Successfully added new stock"),
            @ApiResponse(responseCode = "500", description = "Internal server error while adding stock")
    })
    @PostMapping("/add")
    public ResponseEntity<String> addInventory(@RequestBody Inventory inventory) {
        int result = inventoryService.addStock(inventory.getMedicationId(), inventory.getQuantity());
        if (result <= 0) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        return ResponseEntity.ok("Successfully added new stock");
    }

    @Operation(summary = "Get all inventory items")
    @ApiResponse(responseCode = "200", description = "List of all inventory items retrieved successfully")
    @GetMapping("/all")
    public ResponseEntity<List<InventoryView>> getAllStock() {
        List<InventoryView> output = inventoryService.getInventoryView();
        return ResponseEntity.ok(output);
    }

    @Operation(summary = "Get all low stock items")
    @ApiResponse(responseCode = "200", description = "List of low stock items retrieved successfully")
    @GetMapping("/lowStock")
    public ResponseEntity<List<InventoryView>> getLowStockItems() {
        List<InventoryView> output = inventoryService.getLowStockItems();
        return ResponseEntity.ok(output);
    }

    @Operation(summary = "Get current stock of a medication by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Stock quantity retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Medication not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Integer> getStockById(@PathVariable("id") int medicationId) {
        int output = inventoryService.getStock(medicationId);
        if (output <= 0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(output);
    }

    @Operation(summary = "Update stock quantity for a medication by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Stock updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input for stock or medication ID"),
            @ApiResponse(responseCode = "404", description = "Medication not found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Inventory> updateStock(
            @PathVariable("id") int medicationId,
            @RequestBody int quantity) {

        if (quantity <= 0 || medicationId <= 0) {
            return ResponseEntity.badRequest().build();
        }
        Inventory inv = inventoryService.updateStock(medicationId, quantity);
        if (inv == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(inv);
    }

    @Operation(summary = "Deduct stock quantity for a medication by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Stock deducted successfully"),
            @ApiResponse(responseCode = "404", description = "Medication not found or insufficient stock")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deductStock(
            @PathVariable("id") int medicationId,
            @RequestBody int quantity) {

        boolean output = inventoryService.deductStock(medicationId, quantity);
        if (!output) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok("Deducted stock quantity by: " + quantity);
    }
}
