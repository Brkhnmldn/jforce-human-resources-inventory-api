package com.berkhanmildan.stajprojesi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.berkhanmildan.stajprojesi.entity.Title;


	@Repository 
	public interface TitleRepository extends JpaRepository<Title, Long> {
}
