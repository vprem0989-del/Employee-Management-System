
package com.ems.employee_management_system.service;

import com.ems.employee_management_system.dto.EmployeeRequest;
import com.ems.employee_management_system.entity.Department;
import com.ems.employee_management_system.entity.Employee;
import com.ems.employee_management_system.repository.DepartmentRepository;
import com.ems.employee_management_system.repository.EmployeeRepository;
import com.ems.employee_management_system.exception.ResourceNotFoundException;
import com.ems.employee_management_system.exception.DuplicateResourceException;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class EmployeeService {

    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeService.class);

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository,
                           DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    // Get all employees
    public Page<Employee> getAllEmployees(Pageable pageable) {
        logger.info("Fetching all employees");
        return employeeRepository.findAll(pageable);
    }

    // Create new employee
    public Employee createEmployee(EmployeeRequest request) {

        logger.info("Creating new employee");

        if (employeeRepository.findByEmail(request.getEmail()).isPresent()) {
            logger.warn("Duplicate employee email detected");

            throw new DuplicateResourceException(
                    "Employee already exists with email: " + request.getEmail()
            );
        }

        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with id: " + request.getDepartmentId()));

        Employee employee = new Employee();

        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setPhone(request.getPhone());
        employee.setSalary(request.getSalary());
        employee.setJoiningDate(request.getJoiningDate());
        employee.setDepartment(department);

        Employee savedEmployee = employeeRepository.save(employee);

        logger.info("Employee created successfully with ID: {}", savedEmployee.getId());

        return savedEmployee;
    }

    // Update existing employee
    @CacheEvict(value = "employees", key = "#id")
    public Employee updateEmployee(Long id, EmployeeRequest request) {

        logger.info("Updating employee with ID: {}", id);

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with id: " + id));

        employeeRepository.findByEmail(request.getEmail())
                .filter(existingEmployee -> !existingEmployee.getId().equals(id))
                .ifPresent(existingEmployee -> {
                    throw new DuplicateResourceException(
                            "Employee already exists with email: " + request.getEmail()
                    );
                });

        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with id: " + request.getDepartmentId()));

        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setPhone(request.getPhone());
        employee.setSalary(request.getSalary());
        employee.setJoiningDate(request.getJoiningDate());
        employee.setDepartment(department);

        Employee updatedEmployee = employeeRepository.save(employee);

        logger.info("Employee updated successfully with ID: {}", updatedEmployee.getId());

        return updatedEmployee;
    }

    // Delete employee
    @CacheEvict(value = "employees", key = "#id")
    public void deleteEmployee(Long id) {

        logger.info("Deleting employee with ID: {}", id);

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with id: " + id));

        employeeRepository.delete(employee);

        logger.info("Employee deleted successfully with ID: {}", id);
    }

    // Get employee by ID
    // Get employee by ID
    @Cacheable(value = "employees", key = "#id")
    public Employee getEmployeeById(Long id) {

        logger.info("Fetching employee with ID: {}", id);

        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with id: " + id));
    }

    // Get employee by email
    public Employee getEmployeeByEmail(String email) {

        return employeeRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with email: " + email));
    }

    // Get employees by department ID
    public List<Employee> getEmployeesByDepartment(Long departmentId) {

        return employeeRepository.findByDepartmentId(departmentId);
    }

    // Search employees by first name
    public List<Employee> searchEmployeesByFirstName(String firstName) {

        return employeeRepository.findByFirstNameContainingIgnoreCase(firstName);
    }

    // Filter employees by status
    public List<Employee> getEmployeesByStatus(String status) {

        return employeeRepository.findByStatusIgnoreCase(status);
    }

    // Combined employee search and filtering
    public Page<Employee> filterEmployees(
            String firstName,
            String status,
            Long departmentId,
            Pageable pageable) {

        return employeeRepository.filterEmployees(
                firstName,
                status,
                departmentId,
                pageable
        );
    }

    // Update employee status
    @CacheEvict(value = "employees", key = "#id")
    public Employee updateEmployeeStatus(Long id, String status) {

        logger.info("Updating employee status for ID: {}", id);

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with id: " + id));

        if (!status.equalsIgnoreCase("ACTIVE") &&
                !status.equalsIgnoreCase("INACTIVE")) {
            throw new IllegalArgumentException("Invalid employee status");
        }

        employee.setStatus(status.toUpperCase());

        Employee savedEmployee = employeeRepository.save(employee);

        logger.info("Employee status updated successfully for ID: {}", id);

        return savedEmployee;
    }
}
