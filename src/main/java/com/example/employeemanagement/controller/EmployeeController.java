
package com.example.employeemanagement.controller;

import com.example.employeemanagement.dto.EmployeeRequestDTO;
import com.example.employeemanagement.dto.EmployeeResponseDTO;
import com.example.employeemanagement.service.EmployeeService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeController.class);

    private final EmployeeService employeeService;

    // CONSTRUCTOR INJECTION
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // CREATE EMPLOYEE
    // POST /api/employees

    @PostMapping
    public ResponseEntity<EmployeeResponseDTO> createEmployee(
            @Valid @RequestBody EmployeeRequestDTO request) {

        logger.info("API request received: Create employee");

        EmployeeResponseDTO response =
                employeeService.createEmployee(request);

        logger.info("Employee created successfully. ID: {}",
                response.getId());

        return new ResponseEntity<>(
                response,
                HttpStatus.CREATED
        );
    }

    // GET ALL EMPLOYEES
    // GET /api/employees

    @GetMapping
    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployees() {

        logger.info("API request received: Get all employees");

        List<EmployeeResponseDTO> employees =
                employeeService.getAllEmployees();

        logger.debug("Total employees retrieved: {}",
                employees.size());

        logger.info("Get all employees request completed successfully");

        return ResponseEntity.ok(employees);
    }

    // GET EMPLOYEE BY ID
    // GET /api/employees/{id}

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeById(
            @PathVariable Long id) {

        logger.info("API request received: Get employee by ID: {}", id);

        EmployeeResponseDTO employee =
                employeeService.getEmployeeById(id);

        logger.info("Employee retrieved successfully. ID: {}", id);

        return ResponseEntity.ok(employee);
    }

    // UPDATE EMPLOYEE
    // PUT /api/employees/{id}

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequestDTO request) {

        logger.info("API request received: Update employee ID: {}", id);

        EmployeeResponseDTO response =
                employeeService.updateEmployee(id, request);

        logger.info("Employee updated successfully. ID: {}", id);

        return ResponseEntity.ok(response);
    }

    // DELETE EMPLOYEE
    // DELETE /api/employees/{id}

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(
            @PathVariable Long id) {

        logger.info("API request received: Delete employee ID: {}", id);

        employeeService.deleteEmployee(id);

        logger.info("Employee deleted successfully. ID: {}", id);

        return ResponseEntity.noContent().build();
    }
}
