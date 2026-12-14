package com.EmployeeManagement.employeeapp.dto;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
public record EmployeeResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phone,
        String department,
        String designation,
        BigDecimal salary,
        LocalDate joiningDate,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}