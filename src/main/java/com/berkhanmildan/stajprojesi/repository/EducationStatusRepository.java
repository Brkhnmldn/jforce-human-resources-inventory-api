package com.berkhanmildan.stajprojesi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.berkhanmildan.stajprojesi.entity.EducationStatus;


	@Repository 
	public interface EducationStatusRepository extends JpaRepository<EducationStatus, Long> {
	 

	}
