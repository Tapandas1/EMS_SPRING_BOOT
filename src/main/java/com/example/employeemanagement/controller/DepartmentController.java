
package com.example.employeemanagement.controller;

import com.example.employeemanagement.dto.DepartmentRequestDTO;
import com.example.employeemanagement.dto.DepartmentResponseDTO;
import com.example.employeemanagement.service.DepartmentService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private static final Logger logger =
            LoggerFactory.getLogger(DepartmentController.class);

    private final DepartmentService departmentService;

    // CONSTRUCTOR INJECTION
    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    // CREATE DEPARTMENT
    // POST /api/departments

    @PostMapping
    public ResponseEntity<DepartmentResponseDTO> createDepartment(
            @Valid @RequestBody DepartmentRequestDTO request) {

        logger.info("API request received: Create department");

        DepartmentResponseDTO response =
                departmentService.createDepartment(request);

        logger.info("Department created successfully. ID: {}",
                response.getId());

        return new ResponseEntity<>(
                response,
                HttpStatus.CREATED
        );
    }

    // GET ALL DEPARTMENTS
    // GET /api/departments

    @GetMapping
    public ResponseEntity<List<DepartmentResponseDTO>> getAllDepartments() {

        logger.info("API request received: Get all departments");

        List<DepartmentResponseDTO> departments =
                departmentService.getAllDepartments();

        logger.debug("Total departments retrieved: {}",
                departments.size());

        logger.info("Get all departments request completed successfully");

        return ResponseEntity.ok(departments);
    }

    // GET DEPARTMENT BY ID
    // GET /api/departments/{id}

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentResponseDTO> getDepartmentById(
            @PathVariable Long id) {

        logger.info("API request received: Get department by ID: {}", id);

        DepartmentResponseDTO department =
                departmentService.getDepartmentById(id);

        logger.info("Department retrieved successfully. ID: {}", id);

        return ResponseEntity.ok(department);
    }

    // UPDATE DEPARTMENT
    // PUT /api/departments/{id}

    @PutMapping("/{id}")
    public ResponseEntity<DepartmentResponseDTO> updateDepartment(
            @PathVariable Long id,
            @Valid @RequestBody DepartmentRequestDTO request) {

        logger.info("API request received: Update department ID: {}", id);

        DepartmentResponseDTO response =
                departmentService.updateDepartment(id, request);

        logger.info("Department updated successfully. ID: {}", id);

        return ResponseEntity.ok(response);
    }

    // DELETE DEPARTMENT
    // DELETE /api/departments/{id}

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartment(
            @PathVariable Long id) {

        logger.info("API request received: Delete department ID: {}", id);

        departmentService.deleteDepartment(id);

        logger.info("Department deleted successfully. ID: {}", id);

        return ResponseEntity.noContent().build();
    }
}
