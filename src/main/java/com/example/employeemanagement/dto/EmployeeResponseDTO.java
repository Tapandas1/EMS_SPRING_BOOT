package com.example.employeemanagement.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class EmployeeResponseDTO {

    private Long id;

    private String employeeCode;

    private String name;

    private String email;

    private BigDecimal salary;

    private String designation;

    private LocalDate joiningDate;

    private String status;

    private Long departmentId;

    private String departmentName;


    // ========================================
    // CONSTRUCTOR
    // ========================================

    public EmployeeResponseDTO() {
    }


    public EmployeeResponseDTO(
            Long id,
            String employeeCode,
            String name,
            String email,
            BigDecimal salary,
            String designation,
            LocalDate joiningDate,
            String status,
            Long departmentId,
            String departmentName) {

        this.id = id;
        this.employeeCode = employeeCode;
        this.name = name;
        this.email = email;
        this.salary = salary;
        this.designation = designation;
        this.joiningDate = joiningDate;
        this.status = status;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
    }


    // ========================================
    // GETTERS AND SETTERS
    // ========================================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }


    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }


    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        this.joiningDate = joiningDate;
    }


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }


    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
}