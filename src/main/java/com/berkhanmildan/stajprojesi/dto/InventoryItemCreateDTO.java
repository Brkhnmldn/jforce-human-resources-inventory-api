package com.berkhanmildan.stajprojesi.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class InventoryItemCreateDTO {
    private String brand;
    private String model;
    private String serialNumber;
    private LocalDate entryDate;

    // Envanter tipini belirtmek için sadece ID'sini alacağız.
    private Long inventoryTypeId;
}