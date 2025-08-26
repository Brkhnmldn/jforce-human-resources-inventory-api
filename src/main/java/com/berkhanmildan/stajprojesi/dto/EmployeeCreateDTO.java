package com.berkhanmildan.stajprojesi.dto;

import com.berkhanmildan.stajprojesi.enumeration.Gender;
import com.berkhanmildan.stajprojesi.enumeration.MaritalStatus;
import lombok.Data;
import java.time.LocalDate;

@Data 
public class EmployeeCreateDTO {
    private String name;
    private String surname;
    private Gender gender;
    private LocalDate birthDate;
    private MaritalStatus maritalStatus;
    private String tckn;
    private String registrationNumber;
    private LocalDate startDate;

    // İlişkili tablolar için sadece ID'lerini alacağız.
    private Long departmentId;
    private Long titleId;
    private Long educationStatusId;
}