package com.berkhanmildan.stajprojesi.entity;

import java.time.LocalDate;


import com.berkhanmildan.stajprojesi.enumeration.Gender;
import com.berkhanmildan.stajprojesi.enumeration.MaritalStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;



@Entity
@Table(name = "employee")
@Data
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "name" , nullable = false, length = 50)
	private String name;
	
	@Column(name = "surname" , nullable = false, length = 50)
	private String surname;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "gender" , nullable = false)
	private Gender gender;
	
	@Column(name = "birth_date" , nullable = false)
	private LocalDate birthDate;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "marital_status" , nullable = false)
	private MaritalStatus maritalStatus;
	
	@Column(name = "tckn" , nullable = false, unique = true, length = 11)
	private String tckn;
	
	@Column(name = "registration_number" , nullable = false, unique = true)
	private String registrationNumber;
	
	@Column(name = "is_active" , nullable = false)
	private boolean isActive = true;
	
	@Column(name = "profile_photo_url")
	private String profilePhotoUrl;
	
	@Column(name = "start_date" , nullable = false)
	private LocalDate startDate;
	
	@Column(name = "end_date" )
	private LocalDate endDate;
	
	@ManyToOne
	@JoinColumn(name = "department_id" , nullable = false)
	private Department department;
	
	@ManyToOne
	@JoinColumn(name = "title_id", nullable = false)
    private Title title;
	
	@ManyToOne
	 @JoinColumn(name = "education_status_id")
	 private EducationStatus educationStatus;
	
	
	
	
}
