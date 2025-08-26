package com.berkhanmildan.stajprojesi.dto;

import lombok.Data;

@Data
public class EmployeeViewDTO {
    private Long id;
    private String name;
    private String surname;
    private String registrationNumber;
    private boolean isActive;

   
    private String departmentName;
    private String titleName;
}