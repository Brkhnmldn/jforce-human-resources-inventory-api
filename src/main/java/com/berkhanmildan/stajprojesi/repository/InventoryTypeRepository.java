package com.berkhanmildan.stajprojesi.repository;

import com.berkhanmildan.stajprojesi.entity.InventoryType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryTypeRepository extends JpaRepository<InventoryType, Long> {
  }