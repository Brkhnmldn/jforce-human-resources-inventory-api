package com.berkhanmildan.stajprojesi.repository;

import com.berkhanmildan.stajprojesi.entity.InventoryItem;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryItemRepository extends JpaRepository<InventoryItem, Long> {

	@Query("SELECT i FROM InventoryItem i WHERE (:typeId IS NULL OR i.inventoryType.id = :typeId)")
	List<InventoryItem> searchByType(@Param("typeId") Long typeId);
}