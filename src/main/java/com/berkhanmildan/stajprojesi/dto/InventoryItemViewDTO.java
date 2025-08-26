package com.berkhanmildan.stajprojesi.dto;

import com.berkhanmildan.stajprojesi.enumeration.InventoryStatus;
import lombok.Data;

@Data
public class InventoryItemViewDTO {
    private Long id;
    private String brand;
    private String model;
    private String serialNumber;
    private InventoryStatus status;

    // Cevapta tipin ID'si yerine adını döneceğiz.
    private String inventoryTypeName;
}