package com.berkhanmildan.stajprojesi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.berkhanmildan.stajprojesi.entity.Department;


	@Repository
	public interface DepartmentRepository extends JpaRepository<Department, Long> {
	}
