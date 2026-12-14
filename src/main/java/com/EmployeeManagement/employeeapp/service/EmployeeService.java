package com.EmployeeManagement.employeeapp.service;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.EmployeeManagement.employeeapp.dto.EmployeeRequest;
import com.EmployeeManagement.employeeapp.dto.EmployeeResponse;
import com.EmployeeManagement.employeeapp.entity.Employee;
import com.EmployeeManagement.employeeapp.exception.DuplicateResourceException;
import com.EmployeeManagement.employeeapp.exception.ResourceNotFoundException;
import com.EmployeeManagement.employeeapp.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Transactional
    public EmployeeResponse create(EmployeeRequest request) {
        String email = request.email().trim().toLowerCase();

        if (employeeRepository.existsByEmail(email)) {
            throw new DuplicateResourceException("Employee already exists with email: " + email);
        }

        Employee employee = new Employee();
        applyRequest(employee, request);
        return toResponse(employeeRepository.save(employee));
    }

    @Transactional(readOnly = true)
    public EmployeeResponse getById(Long id) {
        return toResponse(findOrThrow(id));
    }

    @Transactional(readOnly = true)
    public Page<EmployeeResponse> getAll(String department, Pageable pageable) {
        Page<Employee> page;
        if (department == null || department.isBlank()) {
            page = employeeRepository.findAll(pageable);
        } else {
            page = employeeRepository.findByDepartmentIgnoreCase(department.trim(), pageable);
        }
        return page.map(this::toResponse);
    }

    @Transactional
    public EmployeeResponse update(Long id, EmployeeRequest request) {
        Employee employee = findOrThrow(id);
        String email = request.email().trim().toLowerCase();

        if (employeeRepository.existsByEmailAndIdNot(email, id)) {
            throw new DuplicateResourceException("Another employee already uses email: " + email);
        }

        applyRequest(employee, request);
        return toResponse(employeeRepository.save(employee));
    }

    @Transactional
    public void delete(Long id) {
        Employee employee = findOrThrow(id);
        employeeRepository.delete(employee);
    }


    private Employee findOrThrow(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
    }

    private void applyRequest(Employee employee, EmployeeRequest request) {
        employee.setFirstName(request.firstName().trim());
        employee.setLastName(request.lastName().trim());
        employee.setEmail(request.email().trim().toLowerCase());
        employee.setPhone(request.phone());
        employee.setDepartment(request.department().trim());
        employee.setDesignation(request.designation().trim());
        employee.setSalary(request.salary());
        employee.setJoiningDate(request.joiningDate());
    }

    private EmployeeResponse toResponse(Employee e) {
        return new EmployeeResponse(
                e.getId(), e.getFirstName(), e.getLastName(), e.getEmail(), e.getPhone(),
                e.getDepartment(), e.getDesignation(), e.getSalary(), e.getJoiningDate(),
                e.getCreatedAt(), e.getUpdatedAt());
    }
}