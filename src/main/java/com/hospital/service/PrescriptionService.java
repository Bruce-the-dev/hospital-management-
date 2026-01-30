package com.hospital.service;


import com.hospital.exception.ResourceNotFoundException;
import com.hospital.model.Prescription;
import com.hospital.model.PrescriptionMedication;
import com.hospital.model.dto.PrescriptionReportDTO;
import com.hospital.repository.MedicationRepo;
import com.hospital.repository.PrescriptionMedicationRepo;
import com.hospital.repository.PrescriptionRepo;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.*;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PrescriptionService {

    private final PrescriptionRepo prescriptionDAO;
    private final PrescriptionMedicationRepo prescriptionMedicationDAO;
    private final MedicationRepo medicationDAO;
    private final InventoryService inventoryService;

    private final Map<Integer, List<PrescriptionReportDTO>> prescriptionCache = new HashMap<>();

    public Prescription addPrescription(Prescription prescription, List<PrescriptionMedication> medications) {
        // Validate stock
        for (PrescriptionMedication pm : medications) {
            if (!inventoryService.checkStock(pm.getMedicationId(), Integer.parseInt(pm.getDosage()))) {
                throw new RuntimeException("Insufficient stock for medication ID: " + pm.getMedicationId());
            }
        }

        prescription.setIssuedDate(LocalDate.now());
        Prescription saved = prescriptionDAO.addPrescription(prescription);
        if (saved == null) {
            throw new RuntimeException("Could not create prescription for appointment " + prescription.getAppointmentId());
        }

        // Add medications and deduct stock
        for (PrescriptionMedication pm : medications) {
            pm.setPrescriptionId(saved.getPrescriptionId());
            prescriptionMedicationDAO.addMedicationToPrescription(pm);
            inventoryService.deductStock(pm.getMedicationId(), Integer.parseInt(pm.getDosage()));
        }

        // Invalidate cache
        prescriptionCache.remove(saved.getPrescriptionId());
        prescriptionCache.remove(0); // clear all reports cache

        return saved;
    }

    public Prescription getPrescriptionById(int id) {
        Prescription p = prescriptionDAO.getByAppointmentId(id);
        if (p == null) {
            throw new ResourceNotFoundException("Prescription with ID " + id + " not found");
        }
        return p;
    }

    public List<PrescriptionReportDTO> getAllPrescriptionReports() {
        if (!prescriptionCache.containsKey(0)) {
            List<PrescriptionReportDTO> reports = prescriptionDAO.getAllPrescriptionReports();
            prescriptionCache.put(0, reports);
        }
        return prescriptionCache.get(0);
    }

    public List<PrescriptionReportDTO> getReportsByPatient(int patientId) {
        if (!prescriptionCache.containsKey(patientId)) {
            List<PrescriptionReportDTO> reports = prescriptionDAO.getReportsByPatient(patientId);
            prescriptionCache.put(patientId, reports);
        }
        return prescriptionCache.get(patientId);
    }

    public List<PrescriptionReportDTO> getReportsByDoctor(int doctorId) {
        if (!prescriptionCache.containsKey(-doctorId)) {
            List<PrescriptionReportDTO> reports = prescriptionDAO.getReportsByDoctor(doctorId);
            prescriptionCache.put(-doctorId, reports);
        }
        return prescriptionCache.get(-doctorId);
    }

    public boolean deletePrescription(int id) {
        int existing = prescriptionDAO.deletePrescription(id);
        if (existing <=0) {
            throw new ResourceNotFoundException("Prescription with ID " + id + " not found");
        }

        // Return stock for medications
        List<PrescriptionMedication> meds = prescriptionMedicationDAO.getMedicationsByPrescription(id);
        for (PrescriptionMedication pm : meds) {
            inventoryService.updateStock(pm.getMedicationId(), Integer.parseInt(pm.getDosage()));
        }

        // Delete medications and prescription
        prescriptionMedicationDAO.deleteMedicationsByPrescription(id);
        prescriptionDAO.deletePrescription(id);

        // Invalidate cache
        prescriptionCache.remove(id);
        prescriptionCache.remove(0);
        return true;
    }

    public void invalidateCache() {
        prescriptionCache.clear();
    }

}
