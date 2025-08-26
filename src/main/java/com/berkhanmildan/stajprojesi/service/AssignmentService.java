package com.berkhanmildan.stajprojesi.service;

import com.berkhanmildan.stajprojesi.dto.AssignmentCreateDTO;

import com.berkhanmildan.stajprojesi.dto.AssignmentViewDTO;
import com.berkhanmildan.stajprojesi.entity.Employee;
import com.berkhanmildan.stajprojesi.entity.InventoryItem;
import com.berkhanmildan.stajprojesi.entity.PersonnelInventory;
import com.berkhanmildan.stajprojesi.enumeration.InventoryStatus;
import com.berkhanmildan.stajprojesi.repository.EmployeeRepository;
import com.berkhanmildan.stajprojesi.repository.InventoryItemRepository;
import com.berkhanmildan.stajprojesi.repository.PersonnelInventoryRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AssignmentService {

    private final PersonnelInventoryRepository personnelInventoryRepository;
    private final EmployeeRepository employeeRepository;
    private final InventoryItemRepository inventoryItemRepository;

    public AssignmentService(PersonnelInventoryRepository personnelInventoryRepository, EmployeeRepository employeeRepository, InventoryItemRepository inventoryItemRepository) {
        this.personnelInventoryRepository = personnelInventoryRepository;
        this.employeeRepository = employeeRepository;
        this.inventoryItemRepository = inventoryItemRepository;
    }

    public List<AssignmentViewDTO> getAssignmentsForEmployee(Long employeeId) {
        return personnelInventoryRepository.findByEmployeeId(employeeId)
                .stream()
                .map(this::convertToViewDTO)
                .collect(Collectors.toList());
    }

    @Transactional 
    public AssignmentViewDTO assignItem(AssignmentCreateDTO createDTO) {
        //  İlgili Personeli ve Envanteri bul. Bulamazsan hata fırlat.
        Employee employee = employeeRepository.findById(createDTO.getEmployeeId())
                .orElseThrow(() -> new EntityNotFoundException("Employee not found"));

        InventoryItem item = inventoryItemRepository.findById(createDTO.getInventoryItemId())
                .orElseThrow(() -> new EntityNotFoundException("Inventory Item not found"));

        // Envanterin durumu "IN_STOCK"  değilse hata ver.
        if (item.getStatus() != InventoryStatus.IN_STOCK) {
            throw new IllegalStateException("Inventory item is not available for assignment. Current status: " + item.getStatus());
        }

        //Envanterin durumunu "ASSIGNED" (Zimmetli) olarak güncelle.
        item.setStatus(InventoryStatus.ASSIGNED);
        inventoryItemRepository.save(item);

        // Yeni bir zimmet kaydı oluştur.
        PersonnelInventory newAssignment = new PersonnelInventory();
        newAssignment.setEmployee(employee);
        newAssignment.setInventoryItem(item);
        newAssignment.setAssignmentDate(LocalDate.now()); // Zimmet tarihi olarak şimdiki zamanı ata.

        final PersonnelInventory savedAssignment = personnelInventoryRepository.save(newAssignment);

        // Oluşturulan kaydı DTO'ya çevirip geri dön.
        return convertToViewDTO(savedAssignment);
    }
    

    @Transactional
    public AssignmentViewDTO returnItem(Long assignmentId) {
        // İlgili zimmet kaydını ID ile bul. Bulamazsan hata fırlat.
        PersonnelInventory assignment = personnelInventoryRepository.findById(assignmentId)
                .orElseThrow(() -> new EntityNotFoundException("Assignment not found with id: " + assignmentId));

        // Eğer bu zimmet zaten iade edilmişse, tekrar iade edilemez.
        if (assignment.getReturnDate() != null) {
            throw new IllegalStateException("This item has already been returned.");
        }

        // Zimmete bağlı envanter kalemini bul.
        InventoryItem item = assignment.getInventoryItem();

        // Envanterin durumunu tekrar "IN_STOCK" olarak güncelle.
        item.setStatus(InventoryStatus.IN_STOCK);
        inventoryItemRepository.save(item);

        // Zimmet kaydına geri dönüş tarihini bugünün tarihi olarak ata.
        assignment.setReturnDate(LocalDate.now());
        final PersonnelInventory returnedAssignment = personnelInventoryRepository.save(assignment);

        // Güncellenmiş zimmet kaydını DTO ya çevirip geri dön.
        return convertToViewDTO(returnedAssignment);
    }

    private AssignmentViewDTO convertToViewDTO(PersonnelInventory entity) {
        AssignmentViewDTO dto = new AssignmentViewDTO();
        dto.setAssignmentId(entity.getId());
        dto.setInventoryItemId(entity.getInventoryItem().getId());
        dto.setInventoryItemBrand(entity.getInventoryItem().getBrand());
        dto.setInventoryItemModel(entity.getInventoryItem().getModel());
        dto.setInventoryItemSerialNumber(entity.getInventoryItem().getSerialNumber());
        dto.setAssignmentDate(entity.getAssignmentDate());
        return dto;
    }
}