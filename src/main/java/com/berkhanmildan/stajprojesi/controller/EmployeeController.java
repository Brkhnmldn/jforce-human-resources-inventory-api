package com.berkhanmildan.stajprojesi.controller;

import com.berkhanmildan.stajprojesi.dto.EmployeeCreateDTO;
import com.berkhanmildan.stajprojesi.dto.EmployeeUpdateDTO;
import com.berkhanmildan.stajprojesi.dto.EmployeeViewDTO;
import com.berkhanmildan.stajprojesi.service.EmployeeServices;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
@PreAuthorize("hasAnyRole('IK', 'ADMIN')")
public class EmployeeController {

    private final EmployeeServices employeeServices;

    public EmployeeController(EmployeeServices employeeServices) {
        this.employeeServices = employeeServices;
    }
    
 // İsime göre çalışanları arayan veya tüm çalışanları listeleyen endpoint.
    @GetMapping
    public List<EmployeeViewDTO> getEmployees(@RequestParam(required = false) String name) {
        return employeeServices.searchEmployeesByName(name);
    }

    // Yeni bir çalışan kaydı oluşturan endpoint.
    @PostMapping
    public EmployeeViewDTO createEmployee(@RequestBody EmployeeCreateDTO newEmployeeDTO) {
        return employeeServices.createEmployee(newEmployeeDTO);
    }

    // ID'si belirtilen mevcut bir çalışanın bilgilerini güncelleyen endpoint.
    @PutMapping("/{id}")
    public EmployeeViewDTO updateEmployee(@PathVariable Long id, @RequestBody EmployeeUpdateDTO updateDTO) {
        return employeeServices.updateEmployee(id, updateDTO);
    }
}