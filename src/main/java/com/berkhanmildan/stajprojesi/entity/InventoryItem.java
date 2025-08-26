package com.berkhanmildan.stajprojesi.entity;

import com.berkhanmildan.stajprojesi.enumeration.InventoryStatus;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "inventory_items")
@Data
public class InventoryItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String brand; 
    @Column(nullable = false)
    private String model; 
    @Column(unique = true)
    private String serialNumber; 

    private LocalDate entryDate; 
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InventoryStatus status; 

    @ManyToOne
    @JoinColumn(name = "type_id", nullable = false)
    private InventoryType inventoryType; 
}