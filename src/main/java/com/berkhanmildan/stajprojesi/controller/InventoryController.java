package com.berkhanmildan.stajprojesi.controller;

import com.berkhanmildan.stajprojesi.dto.InventoryItemCreateDTO;
import com.berkhanmildan.stajprojesi.dto.InventoryItemUpdateDTO;
import com.berkhanmildan.stajprojesi.dto.InventoryItemViewDTO;
import com.berkhanmildan.stajprojesi.service.InventoryService;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/inventory")
@PreAuthorize("hasAnyRole('ENVANTER', 'ADMIN')")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }


 // Envanter tipine göre arama yapan endpoint.
    @GetMapping
    public List<InventoryItemViewDTO> searchInventoryItems(@RequestParam(required = false) Long inventoryTypeId) {
        return inventoryService.searchInventoryItems(inventoryTypeId);
    }

    // Yeni bir envanter kalemi oluşturan endpoint.
    @PostMapping
    public InventoryItemViewDTO createInventoryItem(@RequestBody InventoryItemCreateDTO createDTO) {
        return inventoryService.createInventoryItem(createDTO);
    }

    // ID'si belirtilen mevcut bir envanter kalemini güncelleyen endpoint.
    @PutMapping("/{id}")
    public InventoryItemViewDTO updateInventoryItem(@PathVariable Long id, @RequestBody InventoryItemUpdateDTO updateDTO) {
        return inventoryService.updateInventoryItem(id, updateDTO);
    }
}