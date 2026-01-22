package com.hospital.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.hospital.model.Department;
import com.hospital.model.Doctor;
import com.hospital.repository.DepartmentRepo;
import com.hospital.repository.DoctorRepo;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class DoctorService {

    private final DoctorRepo doctorDAO;
    private final Map<Integer, Doctor> doctorCache; // In-memory cache
    private final DepartmentRepo dptDao;

    public void addDoctor(Doctor doctor) {
        Department exist = dptDao.getDepartmentById(doctor.getDepartmentId());
        if (exist != null) {
            boolean success = doctorDAO.addDoctor(doctor);
            if (success) {
                doctorCache.put(doctor.getDoctorId(), doctor); // update cache
            }
        }
    }

    public Doctor getDoctorById(int id) {
        // check cache first
        if (doctorCache.containsKey(id)) {
            return doctorCache.get(id);
        }
        Doctor d = doctorDAO.getDoctorById(id);
        if (d != null) doctorCache.put(d.getDoctorId(), d);
        return d;
    }

    public List<Doctor> getAllDoctors() {
        List<Doctor> allDoctors = doctorDAO.getAllDoctors();
        // update cache
        for (Doctor d : allDoctors) {
            doctorCache.put(d.getDoctorId(), d);
        }
        return allDoctors;
    }

    public void updateDoctor(Doctor doctor) {
        boolean success = doctorDAO.updateDoctor(doctor);
        if (success) {
            doctorCache.put(doctor.getDoctorId(), doctor); // update cache
        }
    }

    public void deleteDoctor(int id) {
        boolean success = doctorDAO.deleteDoctor(id);
        if (success) {
            doctorCache.remove(id); // invalidate cache
        }
    }

    public List<Doctor> searchByLastName(String lastName) {
        return getAllDoctors().stream()
                .filter(d -> d.getLastName().toLowerCase().contains(lastName.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Doctor> searchBySpecialization(String specialization) {
        return getAllDoctors().stream()
                .filter(d -> d.getSpecialization().toLowerCase().contains(specialization.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Doctor> sortByLastName() {
        List<Doctor> list = new ArrayList<>(getAllDoctors());
        list.sort(Comparator.comparing(Doctor::getLastName));
        return list;
    }

    public List<Doctor> sortBySpecialization() {
        List<Doctor> list = new ArrayList<>(getAllDoctors());
        list.sort(Comparator.comparing(Doctor::getSpecialization));
        return list;
    }

    public void clearCache() {
        doctorCache.clear();
    }

}