package com.berkhanmildan.stajprojesi.service;

import com.berkhanmildan.stajprojesi.entity.Department;
import com.berkhanmildan.stajprojesi.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service 
public class DepartmentServices {

    private final DepartmentRepository departmentRepository;

    
    public DepartmentServices(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    
    public Department createDepartment(Department newDepartment) {
        
        return departmentRepository.save(newDepartment);
    }
}