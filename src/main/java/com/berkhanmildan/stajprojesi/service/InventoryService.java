package com.berkhanmildan.stajprojesi.service;

import com.berkhanmildan.stajprojesi.dto.InventoryItemCreateDTO;
import com.berkhanmildan.stajprojesi.dto.InventoryItemUpdateDTO;
import com.berkhanmildan.stajprojesi.dto.InventoryItemViewDTO;
import com.berkhanmildan.stajprojesi.entity.InventoryItem;
import com.berkhanmildan.stajprojesi.entity.InventoryType;
import com.berkhanmildan.stajprojesi.enumeration.InventoryStatus;
import com.berkhanmildan.stajprojesi.repository.InventoryItemRepository;
import com.berkhanmildan.stajprojesi.repository.InventoryTypeRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InventoryService {

    private final InventoryItemRepository inventoryItemRepository;
    private final InventoryTypeRepository inventoryTypeRepository;

 // InventoryService'in çalışması için gereken Repository bağımlılıklarını (veritabanı erişim nesneleri) Spring'in enjekte ettiği kurucu metot.
    public InventoryService(InventoryItemRepository inventoryItemRepository, InventoryTypeRepository inventoryTypeRepository) {
        this.inventoryItemRepository = inventoryItemRepository;
        this.inventoryTypeRepository = inventoryTypeRepository;
    }

    // Belirtilen envanter tipine göre arama yapar, bulduğu sonuçları arayüzde gösterime uygun DTO formatına çevirir ve liste olarak döndürür.
    public List<InventoryItemViewDTO> searchInventoryItems(Long typeId) {
        return inventoryItemRepository.searchByType(typeId)
                .stream()
                .map(this::convertToViewDTO)
                .collect(Collectors.toList());
    }

    // DTO ile gelen yeni envanter kalemi bilgilerini kullanarak bir entity oluşturur, envanter tipini belirler, durumunu "Stokta" olarak ayarlar, veritabanına kaydeder ve oluşturulan kaydı DTO olarak döndürür.
    public InventoryItemViewDTO createInventoryItem(InventoryItemCreateDTO createDTO) {
        InventoryType type = inventoryTypeRepository.findById(createDTO.getInventoryTypeId())
                .orElseThrow(() -> new EntityNotFoundException("InventoryType not found with id: " + createDTO.getInventoryTypeId()));

        InventoryItem item = new InventoryItem();
        item.setBrand(createDTO.getBrand());
        item.setModel(createDTO.getModel());
        item.setSerialNumber(createDTO.getSerialNumber());
        item.setEntryDate(createDTO.getEntryDate());
        item.setInventoryType(type);
        item.setStatus(InventoryStatus.IN_STOCK); // Yeni her envanter stokta başlar.

        return convertToViewDTO(inventoryItemRepository.save(item));
    }

    // Belirtilen ID'ye sahip envanter kalemini bulur, DTO'dan gelen yeni verilerle bilgilerini günceller, değişikliği veritabanına kaydeder ve güncellenmiş kalemin son halini DTO olarak döndürür.
    @Transactional
    public InventoryItemViewDTO updateInventoryItem(Long id, InventoryItemUpdateDTO updateDTO) {
        InventoryItem existingItem = inventoryItemRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Inventory Item not found with id: " + id));

        existingItem.setBrand(updateDTO.getBrand());
        existingItem.setModel(updateDTO.getModel());
        existingItem.setSerialNumber(updateDTO.getSerialNumber());

        InventoryItem updatedItem = inventoryItemRepository.save(existingItem);
        return convertToViewDTO(updatedItem);
    }

    // Veritabanından gelen detaylı InventoryItem entity nesnesini, son kullanıcıya gösterilecek temel bilgileri içeren InventoryItemViewDTO nesnesine dönüştüren yardımcı metot.
    private InventoryItemViewDTO convertToViewDTO(InventoryItem item) {
        InventoryItemViewDTO dto = new InventoryItemViewDTO();
        dto.setId(item.getId());
        dto.setBrand(item.getBrand());
        dto.setModel(item.getModel());
        dto.setSerialNumber(item.getSerialNumber());
        dto.setStatus(item.getStatus());
        dto.setInventoryTypeName(item.getInventoryType().getName());
        return dto;
    }
}