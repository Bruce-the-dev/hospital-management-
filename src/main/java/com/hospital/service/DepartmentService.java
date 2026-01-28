package com.hospital.service;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.hospital.exception.ResourceNotFoundException;
import com.hospital.model.Department;
import com.hospital.repository.DepartmentRepo;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class DepartmentService {

    private final DepartmentRepo departmentDAO;
    private final Map<Integer, Department> departmentCache;

    public Department addDepartment(Department dept) {
        Department success = departmentDAO.addDepartment(dept);
        if (success==null) {
            departmentCache.put(dept.getDepartmentId(), dept);
        }
        return success;
    }

    public Department getDepartmentById(int id) {
        if (departmentCache.containsKey(id)) {
            return departmentCache.get(id);
        }
        Department d = departmentDAO.getDepartmentById(id);
        if (d != null)
            departmentCache.put(d.getDepartmentId(), d);
        return d;
    }

    public List<Department> getAllDepartments() {
        List<Department> all = departmentDAO.getAllDepartments();
        for (Department d : all) {
            departmentCache.put(d.getDepartmentId(), d);
        }
        return all;
    }

    public int updateDepartment(Department dept) {
       if( departmentDAO.getDepartmentById(dept.getDepartmentId()) == null){
        throw new ResourceNotFoundException("No available Department with such Id"+ dept.getDepartmentId());
       };
        boolean success = departmentDAO.updateDepartment(dept);
        if (success) {
            departmentCache.put(dept.getDepartmentId(), dept);
        }
        return dept.getDepartmentId();
    }

    public int deleteDepartment(int id) {
        boolean success = departmentDAO.deleteDepartment(id);
        if (success) {
            departmentCache.remove(id);
            return id;
        }
        return 0;
    }

    public List<Department> searchByName(String name) {
        return getAllDepartments().stream()
                .filter(d -> d.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Department> sortByName() {
        List<Department> list = new ArrayList<>(getAllDepartments());
        list.sort(Comparator.comparing(Department::getName));
        return list;
    }

    // Optional: clear cache
    public void clearCache() {
        departmentCache.clear();
    }
}
