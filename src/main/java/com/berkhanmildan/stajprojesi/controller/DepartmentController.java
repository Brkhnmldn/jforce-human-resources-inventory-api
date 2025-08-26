package com.berkhanmildan.stajprojesi.controller;

import com.berkhanmildan.stajprojesi.entity.Department;
import com.berkhanmildan.stajprojesi.service.DepartmentServices;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/departments")
public class DepartmentController {

    private final DepartmentServices departmentService;

    public DepartmentController(DepartmentServices departmentService) {
        this.departmentService = departmentService;
    }

 // Sistemdeki tüm departmanları listeleyen endpoint.
    @GetMapping
    public List<Department> getAllDepartments() {
        return departmentService.getAllDepartments();
    }


    // Yeni bir departman oluşturan endpoint.
    @PostMapping
    public Department createDepartment(@RequestBody Department newDepartment) {
        return departmentService.createDepartment(newDepartment);
    }
}
