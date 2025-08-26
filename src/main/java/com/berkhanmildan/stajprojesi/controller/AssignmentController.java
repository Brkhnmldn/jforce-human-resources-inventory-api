package com.berkhanmildan.stajprojesi.controller;
import com.berkhanmildan.stajprojesi.dto.AssignmentCreateDTO;
import com.berkhanmildan.stajprojesi.dto.AssignmentViewDTO;
import com.berkhanmildan.stajprojesi.service.AssignmentService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/assignments")
@PreAuthorize("hasAnyRole('IK', 'ADMIN')")
public class AssignmentController {

    private final AssignmentService assignmentService;

    public AssignmentController(AssignmentService assignmentService) {
        this.assignmentService = assignmentService;
    }

    // Bir personele ait tüm zimmetleri getiren endpoint
    @GetMapping("/employee/{employeeId}")
    public List<AssignmentViewDTO> getAssignmentsForEmployee(@PathVariable Long employeeId) {
        return assignmentService.getAssignmentsForEmployee(employeeId);
    }

    // Yeni bir zimmetleme işlemi yapan endpoint
    @PostMapping("/assign")
    public AssignmentViewDTO assignItem(@RequestBody AssignmentCreateDTO createDTO) {
        return assignmentService.assignItem(createDTO);
        
     }
    
    //var olan bir zimmet kaydını güncelleyerek zimmetlenen ürünün iade edilmesini sağlar.
    @PutMapping("/return/{assignmentId}")
    public AssignmentViewDTO returnItem(@PathVariable Long assignmentId) {
        return assignmentService.returnItem(assignmentId);
    }
}