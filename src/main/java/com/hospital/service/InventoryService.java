package com.hospital.service;

import java.time.LocalDateTime;
import java.util.List;

import com.hospital.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import com.hospital.model.Inventory;
import com.hospital.model.Medication;
import com.hospital.model.dto.InventoryView;
import com.hospital.repository.InventoryRepo;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class InventoryService {

    private final InventoryRepo inventoryDAO;
    private final MedicationService medicationService;
    private static final int Low_stock = 10;

    // Update stock
    public Inventory updateStock(int medicationId, int quantity) {
        Inventory inv = inventoryDAO.updateStock(medicationId, quantity);
        if (inv ==null){
            throw new ResourceNotFoundException("No such Inventory found ");
        }
        return inv;
    }

    // Add stock
    public int addStock(int medicationId, int quantity) {
        Inventory inv = new Inventory(medicationId, quantity, LocalDateTime.now());
        return inventoryDAO.addInventory(inv);
    }

    // Check if enough stock exists
    public boolean checkStock(int medicationId, int requiredQuantity) {
        int available = inventoryDAO.getQuantity(medicationId);
        return available >= requiredQuantity;
    }

    // Deduct stock
    public boolean deductStock(int medicationId, int quantity) {
        return inventoryDAO.reduceStock(medicationId, quantity);
    }

    // Get current stock
    public int getStock(int medicationId) {
        return inventoryDAO.getQuantity(medicationId);
    }

    // Fetch all inventory items (for reporting)
    public List<Inventory> getAllInventory() {
        return inventoryDAO.getAllInventory();
    }

    public List<InventoryView> getInventoryView() {
        List<InventoryView> inventory =
                inventoryDAO.getInventoryWithMedication();

        if (inventory == null || inventory.isEmpty()) {
            throw new ResourceNotFoundException("Inventory not found");
        }

        return inventory;
    }

    public List<InventoryView> getLowStockItems() {
        return getInventoryView().stream()
                .filter(i -> i.getQuantity() <= Low_stock)
                .toList();
    }

    public String getMedicationNameById(int medicationId) {
        Medication med = medicationService.getMedicationById(medicationId);
        return med != null ? med.getName() : "Unknown";
    }

}
