
package com.example.employeemanagement.service;

import com.example.employeemanagement.dto.DepartmentRequestDTO;
import com.example.employeemanagement.dto.DepartmentResponseDTO;
import com.example.employeemanagement.entity.Department;
import com.example.employeemanagement.exception.ResourceNotFoundException;
import com.example.employeemanagement.repository.DepartmentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private static final Logger logger =
            LoggerFactory.getLogger(DepartmentService.class);

    private final DepartmentRepository departmentRepository;

    // CONSTRUCTOR INJECTION
    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    // CREATE DEPARTMENT

    public DepartmentResponseDTO createDepartment(
            DepartmentRequestDTO request) {

        logger.info("Starting department creation");

        logger.debug("Department name received: {}", request.getName());

        // DTO -> Entity
        Department department = new Department();
        department.setName(request.getName());

        // Save Entity
        Department savedDepartment =
                departmentRepository.save(department);

        logger.info("Department created successfully. ID: {}",
                savedDepartment.getId());

        // Entity -> Response DTO
        return new DepartmentResponseDTO(
                savedDepartment.getId(),
                savedDepartment.getName()
        );
    }

    // GET ALL DEPARTMENTS

    public List<DepartmentResponseDTO> getAllDepartments() {

        logger.info("Fetching all departments from database");

        List<DepartmentResponseDTO> departments =
                departmentRepository.findAll()
                        .stream()
                        .map(department ->
                                new DepartmentResponseDTO(
                                        department.getId(),
                                        department.getName()
                                )
                        )
                        .toList();

        logger.debug("Total departments found: {}", departments.size());

        logger.info("All departments fetched successfully");

        return departments;
    }

    // GET DEPARTMENT BY ID

    public DepartmentResponseDTO getDepartmentById(Long id) {

        logger.info("Fetching department with ID: {}", id);

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Department not found with ID: {}", id);

                    return new ResourceNotFoundException(
                            "Department not found with id: " + id
                    );
                });

        logger.info("Department fetched successfully. ID: {}", id);

        return new DepartmentResponseDTO(
                department.getId(),
                department.getName()
        );
    }

    // UPDATE DEPARTMENT

    public DepartmentResponseDTO updateDepartment(
            Long id,
            DepartmentRequestDTO request) {

        logger.info("Starting department update. ID: {}", id);

        Department existingDepartment =
                departmentRepository.findById(id)
                        .orElseThrow(() -> {
                            logger.warn(
                                    "Cannot update. Department not found with ID: {}",
                                    id
                            );

                            return new ResourceNotFoundException(
                                    "Department not found with id: " + id
                            );
                        });

        logger.debug("Updating department name for ID: {}", id);

        existingDepartment.setName(request.getName());

        Department updatedDepartment =
                departmentRepository.save(existingDepartment);

        logger.info("Department updated successfully. ID: {}", id);

        return new DepartmentResponseDTO(
                updatedDepartment.getId(),
                updatedDepartment.getName()
        );
    }

    // DELETE DEPARTMENT

    public void deleteDepartment(Long id) {

        logger.info("Starting department deletion. ID: {}", id);

        // First check whether department exists
        departmentRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn(
                            "Cannot delete. Department not found with ID: {}",
                            id
                    );

                    return new ResourceNotFoundException(
                            "Department not found with id: " + id
                    );
                });

        departmentRepository.deleteById(id);

        logger.info("Department deleted successfully. ID: {}", id);
    }
}
