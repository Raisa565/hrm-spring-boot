package com.example.hrm.dto;

import java.math.BigDecimal;

public class EmployeeStatsDto {
    private double averageSalary;
    private String topPaidEmployeeName;
    private BigDecimal topPaidSalary;
    private long totalEmployees;
    
    public EmployeeStatsDto(double averageSalary, String topPaidEmployeeName, BigDecimal topPaidSalary, long totalEmployees) {
        this.averageSalary = averageSalary;
        this.topPaidEmployeeName = topPaidEmployeeName;
        this.topPaidSalary = topPaidSalary;
        this.totalEmployees = totalEmployees;
    }
    
    public double getAverageSalary() { return averageSalary; }
    public String getTopPaidEmployeeName() { return topPaidEmployeeName; }
    public BigDecimal getTopPaidSalary() { return topPaidSalary; }
    public long getTotalEmployees() { return totalEmployees; }
}