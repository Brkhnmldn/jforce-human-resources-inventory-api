package com.berkhanmildan.stajprojesi.controller;

import com.berkhanmildan.stajprojesi.entity.InventoryType;
import com.berkhanmildan.stajprojesi.service.InventoryTypeService;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/inventory-types")
@PreAuthorize("hasAnyRole('ENVANTER', 'ADMIN')")
public class InventoryTypeController {
    private final InventoryTypeService service;

    public InventoryTypeController(InventoryTypeService service) {
        this.service = service;
    }

 // Tüm envanter tiplerini listeleyen endpoint.
    @GetMapping
    public List<InventoryType> getAll() {
        return service.getAll();
    }

    // Yeni bir envanter tipi oluşturan endpoint.
    @PostMapping
    public InventoryType create(@RequestBody InventoryType inventoryType) {
        return service.create(inventoryType);
    }
}