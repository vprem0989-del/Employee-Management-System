
package com.ems.employee_management_system.controller;

import com.ems.employee_management_system.dto.EmployeeRequest;
import com.ems.employee_management_system.entity.Employee;
import com.ems.employee_management_system.service.EmployeeService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Get all employees with pagination
    @GetMapping
    public Page<Employee> getAllEmployees(Pageable pageable) {
        return employeeService.getAllEmployees(pageable);
    }

    // Get employee by ID
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }

    // Create employee
    @PostMapping
    public Employee createEmployee(
            @Valid @RequestBody EmployeeRequest request) {
        return employeeService.createEmployee(request);
    }

    // Update employee
    @PutMapping("/{id}")
    public Employee updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequest request) {

        return employeeService.updateEmployee(id, request);
    }

    // Delete employee
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {

        employeeService.deleteEmployee(id);

        return "Employee deleted successfully with id: " + id;
    }

    // Get employee by email
    @GetMapping("/email/{email}")
    public Employee getEmployeeByEmail(@PathVariable String email) {
        return employeeService.getEmployeeByEmail(email);
    }

    // Get employees by department ID
    @GetMapping("/department/{departmentId}")
    public List<Employee> getEmployeesByDepartment(
            @PathVariable Long departmentId) {

        return employeeService.getEmployeesByDepartment(departmentId);
    }


    // Search employees by first name
    @GetMapping("/search")
    public List<Employee> searchEmployees(
            @RequestParam String name) {

        return employeeService.searchEmployeesByFirstName(name);
    }


    // Filter employees by status
    @GetMapping("/status/{status}")
    public List<Employee> getEmployeesByStatus(
            @PathVariable String status) {

        return employeeService.getEmployeesByStatus(status);
    }



    // Combined employee search and filtering
    @GetMapping("/filter")
    public Page<Employee> filterEmployees(
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Long departmentId,
            Pageable pageable) {

        return employeeService.filterEmployees(
                firstName,
                status,
                departmentId,
                pageable
        );
    }

    @PatchMapping("/{id}/status")
    public Employee updateEmployeeStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return employeeService.updateEmployeeStatus(id, status);
    }
}
