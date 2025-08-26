package com.berkhanmildan.stajprojesi.service;

import com.berkhanmildan.stajprojesi.dto.EmployeeCreateDTO;
import com.berkhanmildan.stajprojesi.dto.EmployeeUpdateDTO;
import com.berkhanmildan.stajprojesi.dto.EmployeeViewDTO;
import com.berkhanmildan.stajprojesi.entity.Department;
import com.berkhanmildan.stajprojesi.entity.EducationStatus;
import com.berkhanmildan.stajprojesi.entity.Employee;
import com.berkhanmildan.stajprojesi.entity.Title;
import com.berkhanmildan.stajprojesi.repository.DepartmentRepository;
import com.berkhanmildan.stajprojesi.repository.EducationStatusRepository;
import com.berkhanmildan.stajprojesi.repository.EmployeeRepository;
import com.berkhanmildan.stajprojesi.repository.TitleRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServices {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final TitleRepository titleRepository;
    private final EducationStatusRepository educationStatusRepository;

 // EmployeeService in çalışması için gereken Repository bağımlılıklarını Spring'in enjekte ettiği kurucu metot.
    public EmployeeServices(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository, TitleRepository titleRepository, EducationStatusRepository educationStatusRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.titleRepository = titleRepository;
        this.educationStatusRepository = educationStatusRepository;
    }

    // Veritabanındaki tüm çalışan kayıtlarını çeker, her birini arayüzde gösterime uygun DTO formatına çevirir ve liste olarak döndürür.
    public List<EmployeeViewDTO> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(this::convertToViewDTO)
                .collect(Collectors.toList());
    }

    // DTO ile gelen yeni çalışan bilgilerini kullanarak bir Employee entitysi oluşturur, ilgili departman ve unvan gibi ilişkileri kurar, veritabanına kaydeder ve sonucunda oluşturulan kaydı DTO olarak döndürür.
    public EmployeeViewDTO createEmployee(EmployeeCreateDTO createDTO) {
        Department department = departmentRepository.findById(createDTO.getDepartmentId())
                .orElseThrow(() -> new EntityNotFoundException("Department not found with id: " + createDTO.getDepartmentId()));

        Title title = titleRepository.findById(createDTO.getTitleId())
                .orElseThrow(() -> new EntityNotFoundException("Title not found with id: " + createDTO.getTitleId()));

        EducationStatus educationStatus = null;
        if (createDTO.getEducationStatusId() != null) {
            educationStatus = educationStatusRepository.findById(createDTO.getEducationStatusId())
                    .orElseThrow(() -> new EntityNotFoundException("Education Status not found with id: " + createDTO.getEducationStatusId()));
        }

        Employee newEmployee = new Employee();
        newEmployee.setName(createDTO.getName());
        newEmployee.setSurname(createDTO.getSurname());
        newEmployee.setGender(createDTO.getGender());
        newEmployee.setBirthDate(createDTO.getBirthDate());
        newEmployee.setMaritalStatus(createDTO.getMaritalStatus());
        newEmployee.setTckn(createDTO.getTckn());
        newEmployee.setRegistrationNumber(createDTO.getRegistrationNumber());
        newEmployee.setStartDate(createDTO.getStartDate());
        newEmployee.setActive(true);

        newEmployee.setDepartment(department);
        newEmployee.setTitle(title);
        newEmployee.setEducationStatus(educationStatus);

        final Employee savedEmployee = employeeRepository.save(newEmployee);

        return convertToViewDTO(savedEmployee);
    }

    // Veritabanından gelen detaylı Employee entity nesnesini, son kullanıcıya gösterilecek temel bilgileri içeren EmployeeViewDTO nesnesine dönüştüren yardımcı metot.
    private EmployeeViewDTO convertToViewDTO(Employee employee) {
        EmployeeViewDTO viewDTO = new EmployeeViewDTO();
        viewDTO.setId(employee.getId());
        viewDTO.setName(employee.getName());
        viewDTO.setSurname(employee.getSurname());
        viewDTO.setRegistrationNumber(employee.getRegistrationNumber());
        viewDTO.setActive(employee.isActive());
        viewDTO.setDepartmentName(employee.getDepartment().getName());
        viewDTO.setTitleName(employee.getTitle().getName());
        return viewDTO;
    }

    // İsim parametresine göre çalışanları arar; eğer isim belirtilmemişse tüm çalışanları, belirtilmişse isme göre (büyük/küçük harf duyarsız) arama yaparak sonuçları DTO listesi olarak döndürür.
    public List<EmployeeViewDTO> searchEmployeesByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return employeeRepository.findAll().stream()
                    .map(this::convertToViewDTO)
                    .collect(Collectors.toList());
        }
        return employeeRepository.findByNameContainingIgnoreCase(name).stream()
                .map(this::convertToViewDTO)
                .collect(Collectors.toList());
    }

    // Belirtilen ID'ye sahip çalışanı bulur, DTO'dan gelen yeni verilerle bilgilerini günceller, değişikliği veritabanına kaydeder ve güncellenmiş çalışanın son halini DTO olarak döndürür.
    @Transactional
    public EmployeeViewDTO updateEmployee(Long id, EmployeeUpdateDTO updateDTO) {
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with id: " + id));

        existingEmployee.setName(updateDTO.getName());
        existingEmployee.setSurname(updateDTO.getSurname());
        existingEmployee.setBirthDate(updateDTO.getBirthDate());

        if (updateDTO.getDepartmentId() != null) {
            Department department = departmentRepository.findById(updateDTO.getDepartmentId())
                    .orElseThrow(() -> new EntityNotFoundException("Department not found"));
            existingEmployee.setDepartment(department);
        }

        if (updateDTO.getTitleId() != null) {
            Title title = titleRepository.findById(updateDTO.getTitleId())
                    .orElseThrow(() -> new EntityNotFoundException("Title not found"));
            existingEmployee.setTitle(title);
        }

        Employee updatedEmployee = employeeRepository.save(existingEmployee);

        return convertToViewDTO(updatedEmployee);
    }
}