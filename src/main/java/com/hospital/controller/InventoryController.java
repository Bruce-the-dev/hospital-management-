package com.hospital.controller;

import com.hospital.model.Doctor;
import com.hospital.model.Inventory;
import com.hospital.model.dto.InventoryView;
import com.hospital.service.DoctorService;
import com.hospital.service.InventoryService;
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
@RequestMapping("/inventory")
public class InventoryController {
    private final InventoryService inventoryService;

    @PostMapping("add")
    public ResponseEntity<String> addInventory(@RequestBody Inventory inventory) {
        int result = inventoryService.addStock(inventory.getQuantity(), inventory.getQuantity());
        if (result <= 0) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        return ResponseEntity.ok("Successfully Added new stock");
    }

    @Operation(summary = "Get all inventory")
    @ApiResponse(responseCode = "200", description = "List of s")
    @GetMapping("/all")
    public ResponseEntity<List<InventoryView>> getAllStock() {
        List<InventoryView> output = inventoryService.getInventoryView();
        return ResponseEntity.ok(output);
    }

    @Operation(summary = "Get all low stock Items")
    @ApiResponse(responseCode = "200", description = "List of s")
    @GetMapping("/lowStock")
    public ResponseEntity<List<InventoryView>> getLowStockItems() {
        List<InventoryView> output = inventoryService.getLowStockItems();
        return ResponseEntity.ok(output);
    }

    @Operation(summary = "Get current stock")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = " found"),
            @ApiResponse(responseCode = "404", description = " not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Integer> getDoctorById(@PathVariable int Medicationid) {
        int output = inventoryService.getStock(Medicationid);
        if (output <= 0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(output);

    }

    @Operation(summary = "Update Stock by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = " updated"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "404", description = " not found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Inventory> updateStock(@PathVariable int MedicationId, @RequestBody int quantity) {
        if (quantity <= 0 || MedicationId <= 0) {
            return ResponseEntity.badRequest().build();
        }
        Inventory inv = inventoryService.updateStock(MedicationId, quantity);
        if (inv == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(inv);
    }

    @Operation(summary = "deduct stock with medication Id")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = " deleted"),
            @ApiResponse(responseCode = "404", description = " not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deductStock(@PathVariable int id, @RequestBody int quantity) {

        boolean output = inventoryService.deductStock(id, quantity);
        if (!output) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok("deducted Stock quantity by: " + quantity);
    }
}
