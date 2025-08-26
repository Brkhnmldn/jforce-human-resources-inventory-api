package com.berkhanmildan.stajprojesi.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class AssignmentViewDTO {
    private Long assignmentId; 
    private Long inventoryItemId;
    private String inventoryItemBrand;
    private String inventoryItemModel;
    private String inventoryItemSerialNumber;
    private LocalDate assignmentDate;
}