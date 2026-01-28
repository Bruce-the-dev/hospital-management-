package com.hospital.repository;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.hospital.model.Inventory;
import com.hospital.model.dto.InventoryView;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class InventoryRepo {
    private final JdbcTemplate jdbcTemplate;

    public int addInventory(Inventory inventory) {
        String sql = "INSERT INTO inventory (medication_id, quantity, last_updated) VALUES (?, ?, ?)";

        System.out.println(inventory.getMedicationId() + " " + inventory.getQuantity());
       int rowsAffected= jdbcTemplate.update(sql, inventory.getMedicationId(),
                inventory.getQuantity(),
                Timestamp.valueOf(inventory.getLastUpdated()));
return rowsAffected;
    }

    // Get current stock of a medication
    public int getQuantity(int medicationId) {
        String sql = "SELECT quantity FROM inventory WHERE medication_id = ?";

        Integer quantity = jdbcTemplate.queryForObject(sql, Integer.class, medicationId);

        return quantity != null ? quantity : 0;
    }

    public Inventory updateStock(int medicationId, int quantity) {
        String sql = "UPDATE inventory SET quantity = ?, last_updated = ? WHERE medication_id = ?";

      int rowsAffected=  jdbcTemplate.update(sql,

                quantity,
                Timestamp.valueOf(LocalDateTime.now()),
                medicationId);
      Inventory inventory = new Inventory(medicationId,quantity,LocalDateTime.now());
if (rowsAffected>0){
    return inventory;
}
return  null;
    }

    // Reduce stock safely (used when prescription is created)
    public boolean reduceStock(int medicationId, int amount) {
        int currentQty = getQuantity(medicationId);
        if (currentQty < amount) {
            return false; // insufficient stock
        }
        updateStock(medicationId, currentQty - amount);
        return true;
    }

    public List<Inventory> getAllInventory() {
        String sql = "SELECT medication_id, quantity, last_updated FROM inventory";

        Inventory inv = new Inventory();
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            inv.setMedicationId(rs.getInt("medication_id"));
            inv.setQuantity(rs.getInt("quantity"));
            inv.setLastUpdated(rs.getTimestamp("last_updated").toLocalDateTime());
            return inv;
        });
    }

    public List<InventoryView> getInventoryWithMedication() {
        String sql = """
                    SELECT i.medication_id, m.name, i.quantity, i.last_updated
                    FROM inventory i
                    JOIN medication m ON i.medication_id = m.medication_id
                    ORDER BY m.name
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->

        new InventoryView(
                rs.getInt("medication_id"),
                rs.getString("name"),
                rs.getInt("quantity"),
                rs.getTimestamp("last_updated").toLocalDateTime()));
    }

}
