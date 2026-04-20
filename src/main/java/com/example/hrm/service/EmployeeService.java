package com.example.hrm.service;

import com.example.hrm.dto.EmployeeRequestDto;
import com.example.hrm.dto.EmployeeResponseDto;
import com.example.hrm.dto.EmployeeStatsDto;
import com.example.hrm.model.Employee;
import com.example.hrm.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {
    private final EmployeeRepository repository;
    
    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }
    
    private EmployeeResponseDto toResponseDto(Employee employee) {
        return new EmployeeResponseDto(
            employee.getId(),
            employee.getName(),
            employee.getPosition(),
            employee.getSalary(),
            employee.getHireDate()
        );
    }
    
    public List<EmployeeResponseDto> findAll() {
        return repository.findAll().stream()
            .map(this::toResponseDto)
            .collect(Collectors.toList());
    }
    
    public Optional<EmployeeResponseDto> findById(Long id) {
        return repository.findById(id).map(this::toResponseDto);
    }
    
    @Transactional
    public EmployeeResponseDto create(EmployeeRequestDto request) {
        Employee employee = new Employee(
            request.getName(),
            request.getPosition(),
            request.getSalary(),
            request.getHireDate()
        );
        Employee saved = repository.save(employee);
        return toResponseDto(saved);
    }
    
    @Transactional
    public boolean delete(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
    
    public List<EmployeeResponseDto> findByPosition(String position) {
        return repository.findByPosition(position).stream()
            .map(this::toResponseDto)
            .collect(Collectors.toList());
    }
    
    public EmployeeStatsDto getStats() {
        List<Employee> employees = repository.findAll();
        
        if (employees.isEmpty()) {
            return new EmployeeStatsDto(0.0, null, BigDecimal.ZERO, 0);
        }
        
        double avg = employees.stream()
            .mapToDouble(e -> e.getSalary().doubleValue())
            .average()
            .orElse(0.0);
        
        Employee top = employees.stream()
            .max((e1, e2) -> e1.getSalary().compareTo(e2.getSalary()))
            .orElse(null);
        
        return new EmployeeStatsDto(
            avg,
            top != null ? top.getName() : null,
            top != null ? top.getSalary() : BigDecimal.ZERO,
            employees.size()
        );
    }
}