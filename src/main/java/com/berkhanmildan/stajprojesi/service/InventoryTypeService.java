package com.berkhanmildan.stajprojesi.service;

import com.berkhanmildan.stajprojesi.entity.InventoryType;
import com.berkhanmildan.stajprojesi.repository.InventoryTypeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InventoryTypeService {
    private final InventoryTypeRepository repository;

    public InventoryTypeService(InventoryTypeRepository repository) {
        this.repository = repository;
    }

    public List<InventoryType> getAll() {
        return repository.findAll();
    }

    public InventoryType create(InventoryType inventoryType) {
        return repository.save(inventoryType);
    }
}