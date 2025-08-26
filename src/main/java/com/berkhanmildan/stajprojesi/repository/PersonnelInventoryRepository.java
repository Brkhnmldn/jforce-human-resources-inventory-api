package com.berkhanmildan.stajprojesi.repository;

import com.berkhanmildan.stajprojesi.entity.PersonnelInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PersonnelInventoryRepository extends JpaRepository<PersonnelInventory, Long> {

    // Spring Data JPA'nın metot isminden sorgu türetme özelliği:
    // Bu metot, "employee" nesnesinin "id" alanına göre arama yapacak bir
    // SQL sorgusunu bizim için otomatik olarak oluşturur.
    // Bir personele ait tüm zimmet kayıtlarını bulmak için kullanacağız.
    List<PersonnelInventory> findByEmployeeId(Long employeeId);
}