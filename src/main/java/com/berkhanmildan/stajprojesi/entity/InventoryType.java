package com.berkhanmildan.stajprojesi.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "inventory_types")
@Data
public class InventoryType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;
}