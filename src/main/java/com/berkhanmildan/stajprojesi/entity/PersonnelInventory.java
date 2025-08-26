package com.berkhanmildan.stajprojesi.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "personnel_inventory")
@Data
public class PersonnelInventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    
    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

   
    @OneToOne 
    @JoinColumn(name = "inventory_item_id", nullable = false, unique = true)
    private InventoryItem inventoryItem;

    @Column(nullable = false)
    private LocalDate assignmentDate; 

    private LocalDate returnDate; 
}