package com.berkhanmildan.stajprojesi.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class EmployeeUpdateDTO {
    // Güncellenmesine izin vereceğimiz alanlar
    private String name;
    private String surname;
    private LocalDate birthDate;
    private Long departmentId;
    private Long titleId;
}