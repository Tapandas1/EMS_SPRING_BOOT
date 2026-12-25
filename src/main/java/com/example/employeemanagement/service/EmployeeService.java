
package com.example.employeemanagement.service;

import com.example.employeemanagement.dto.EmployeeRequestDTO;
import com.example.employeemanagement.dto.EmployeeResponseDTO;
import com.example.employeemanagement.entity.Department;
import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.exception.ResourceNotFoundException;
import com.example.employeemanagement.repository.DepartmentRepository;
import com.example.employeemanagement.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeService.class);

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    // CONSTRUCTOR INJECTION

    public EmployeeService(
            EmployeeRepository employeeRepository,
            DepartmentRepository departmentRepository) {

        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    // CREATE EMPLOYEE

    public EmployeeResponseDTO createEmployee(
            EmployeeRequestDTO request) {

        logger.info("Starting employee creation");

        logger.debug("Looking up department ID: {}",
                request.getDepartmentId());

        // Find Department
        Department department = departmentRepository
                .findById(request.getDepartmentId())
                .orElseThrow(() -> {
                    logger.warn("Department not found with ID: {}",
                            request.getDepartmentId());

                    return new ResourceNotFoundException(
                            "Department not found with id: "
                                    + request.getDepartmentId()
                    );
                });

        // DTO -> Entity
        Employee employee = new Employee();

        employee.setEmployeeCode(request.getEmployeeCode());
        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setSalary(request.getSalary());
        employee.setDesignation(request.getDesignation());
        employee.setJoiningDate(request.getJoiningDate());
        employee.setStatus(request.getStatus());
        employee.setDepartment(department);

        // Save Employee
        Employee savedEmployee =
                employeeRepository.save(employee);

        logger.info("Employee created successfully. ID: {}",
                savedEmployee.getId());

        // Entity -> Response DTO
        return convertToResponseDTO(savedEmployee);
    }

    // GET ALL EMPLOYEES

    public List<EmployeeResponseDTO> getAllEmployees() {

        logger.info("Fetching all employees from database");

        List<EmployeeResponseDTO> employees =
                employeeRepository.findAll()
                        .stream()
                        .map(this::convertToResponseDTO)
                        .toList();

        logger.debug("Total employees found: {}", employees.size());

        logger.info("All employees fetched successfully");

        return employees;
    }

    // GET EMPLOYEE BY ID

    public EmployeeResponseDTO getEmployeeById(Long id) {

        logger.info("Fetching employee with ID: {}", id);

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Employee not found with ID: {}", id);

                    return new ResourceNotFoundException(
                            "Employee not found with id: " + id
                    );
                });

        logger.info("Employee fetched successfully. ID: {}", id);

        return convertToResponseDTO(employee);
    }

    // UPDATE EMPLOYEE

    public EmployeeResponseDTO updateEmployee(
            Long id,
            EmployeeRequestDTO request) {

        logger.info("Starting employee update. ID: {}", id);

        // Find Employee
        Employee existingEmployee =
                employeeRepository.findById(id)
                        .orElseThrow(() -> {
                            logger.warn(
                                    "Cannot update. Employee not found with ID: {}",
                                    id
                            );

                            return new ResourceNotFoundException(
                                    "Employee not found with id: " + id
                            );
                        });

        // Find Department
        logger.debug("Looking up department ID: {}",
                request.getDepartmentId());

        Department department =
                departmentRepository.findById(
                                request.getDepartmentId()
                        )
                        .orElseThrow(() -> {
                            logger.warn(
                                    "Department not found with ID: {} during employee update",
                                    request.getDepartmentId()
                            );

                            return new ResourceNotFoundException(
                                    "Department not found with id: "
                                            + request.getDepartmentId()
                            );
                        });

        // Update Employee
        existingEmployee.setEmployeeCode(request.getEmployeeCode());
        existingEmployee.setName(request.getName());
        existingEmployee.setEmail(request.getEmail());
        existingEmployee.setSalary(request.getSalary());
        existingEmployee.setDesignation(request.getDesignation());
        existingEmployee.setJoiningDate(request.getJoiningDate());
        existingEmployee.setStatus(request.getStatus());
        existingEmployee.setDepartment(department);

        // Save
        Employee updatedEmployee =
                employeeRepository.save(existingEmployee);

        logger.info("Employee updated successfully. ID: {}", id);

        // Entity -> Response DTO
        return convertToResponseDTO(updatedEmployee);
    }

    // DELETE EMPLOYEE

    public void deleteEmployee(Long id) {

        logger.info("Starting employee deletion. ID: {}", id);

        // Check employee exists
        employeeRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Cannot delete. Employee not found with ID: {}",
                            id);

                    return new ResourceNotFoundException(
                            "Employee not found with id: " + id
                    );
                });

        employeeRepository.deleteById(id);

        logger.info("Employee deleted successfully. ID: {}", id);
    }

    // ENTITY -> RESPONSE DTO

    private EmployeeResponseDTO convertToResponseDTO(
            Employee employee) {

        logger.debug("Converting Employee entity to Response DTO. ID: {}",
                employee.getId());

        return new EmployeeResponseDTO(
                employee.getId(),
                employee.getEmployeeCode(),
                employee.getName(),
                employee.getEmail(),
                employee.getSalary(),
                employee.getDesignation(),
                employee.getJoiningDate(),
                employee.getStatus(),
                employee.getDepartment().getId(),
                employee.getDepartment().getName()
        );
    }
}
