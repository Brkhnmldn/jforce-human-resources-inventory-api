package com.berkhanmildan.stajprojesi.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "educationStatus")
@Data
public class EducationStatus {

	@Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY) 
	    private long id;

	    @Column(name = "name", nullable = false, unique = true) 
	    private String name;
}
