package com.example.employeemanagement.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "employees")
public class Employee {

    // ========================================
    // PRIMARY KEY
    // ========================================

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    // ========================================
    // EMPLOYEE CODE
    // Database: employee_code VARCHAR(20)
    // ========================================

    @Column(name = "employee_code", nullable = false, unique = true)
    private String employeeCode;


    // ========================================
    // EMPLOYEE NAME
    // Database: name VARCHAR(100)
    // ========================================

    @Column(nullable = false)
    private String name;


    // ========================================
    // EMAIL
    // Database: email VARCHAR(150)
    // ========================================

    @Column(nullable = false, unique = true)
    private String email;


    // ========================================
    // SALARY
    // Database: DECIMAL(10,2)
    // BigDecimal is used for money
    // ========================================

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal salary;


    // ========================================
    // DESIGNATION
    // Database: designation VARCHAR(100)
    // ========================================

    @Column(nullable = false)
    private String designation;


    // ========================================
    // JOINING DATE
    // Database: joining_date DATE
    // ========================================

    @Column(name = "joining_date", nullable = false)
    private LocalDate joiningDate;


    // ========================================
    // STATUS
    // Database: status VARCHAR(20)
    // Example: ACTIVE / INACTIVE
    // ========================================

    @Column(nullable = false)
    private String status;


    // ========================================
    // DEPARTMENT RELATIONSHIP
    //
    // Many Employees -> One Department
    // ========================================

    @ManyToOne
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;


    // ========================================
    // DEFAULT CONSTRUCTOR
    // Required by JPA
    // ========================================

    public Employee() {
    }


    // ========================================
    // PARAMETERIZED CONSTRUCTOR
    // ========================================

    public Employee(
            String employeeCode,
            String name,
            String email,
            BigDecimal salary,
            String designation,
            LocalDate joiningDate,
            String status,
            Department department) {

        this.employeeCode = employeeCode;
        this.name = name;
        this.email = email;
        this.salary = salary;
        this.designation = designation;
        this.joiningDate = joiningDate;
        this.status = status;
        this.department = department;
    }


    // ========================================
    // GETTER AND SETTER - ID
    // ========================================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    // ========================================
    // GETTER AND SETTER - EMPLOYEE CODE
    // ========================================

    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }


    // ========================================
    // GETTER AND SETTER - NAME
    // ========================================

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    // ========================================
    // GETTER AND SETTER - EMAIL
    // ========================================

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    // ========================================
    // GETTER AND SETTER - SALARY
    // ========================================

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }


    // ========================================
    // GETTER AND SETTER - DESIGNATION
    // ========================================

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }


    // ========================================
    // GETTER AND SETTER - JOINING DATE
    // ========================================

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        this.joiningDate = joiningDate;
    }


    // ========================================
    // GETTER AND SETTER - STATUS
    // ========================================

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    // ========================================
    // GETTER AND SETTER - DEPARTMENT
    // ========================================

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}