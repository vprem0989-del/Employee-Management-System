
package com.ems.employee_management_system.service;

import com.ems.employee_management_system.dto.EmployeeRequest;
import com.ems.employee_management_system.entity.Department;
import com.ems.employee_management_system.entity.Employee;
import com.ems.employee_management_system.exception.DuplicateResourceException;
import com.ems.employee_management_system.exception.ResourceNotFoundException;
import com.ems.employee_management_system.repository.DepartmentRepository;
import com.ems.employee_management_system.repository.EmployeeRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private EmployeeService employeeService;

    // Test 1: Employee found
    @Test
    void getEmployeeByIdShouldReturnEmployee() {

        Employee employee = new Employee();

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        Employee result = employeeService.getEmployeeById(1L);

        assertSame(employee, result);

        verify(employeeRepository).findById(1L);
    }

    // Test 2: Employee not found
    @Test
    void getEmployeeByIdShouldThrowExceptionWhenNotFound() {

        when(employeeRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> employeeService.getEmployeeById(999L)
        );

        verify(employeeRepository).findById(999L);
    }

    // Test 3: Employee successfully created
    @Test
    void createEmployeeShouldSaveEmployee() {

        EmployeeRequest request = new EmployeeRequest();

        request.setFirstName("Rahul");
        request.setLastName("Sharma");
        request.setEmail("rahul.test@gmail.com");
        request.setPhone("9876543210");
        request.setSalary(new BigDecimal("45000"));
        request.setJoiningDate(LocalDate.of(2026, 1, 10));
        request.setDepartmentId(1L);

        Department department = new Department();

        when(departmentRepository.findById(1L))
                .thenReturn(Optional.of(department));

        Employee savedEmployee = new Employee();

        when(employeeRepository.save(any(Employee.class)))
                .thenReturn(savedEmployee);

        Employee result = employeeService.createEmployee(request);

        assertSame(savedEmployee, result);

        verify(employeeRepository).save(any(Employee.class));
    }

    // Test 4: Duplicate email
    @Test
    void createEmployeeShouldThrowExceptionWhenEmailAlreadyExists() {

        EmployeeRequest request = new EmployeeRequest();
        request.setEmail("rahul@gmail.com");

        Employee existingEmployee = new Employee();

        when(employeeRepository.findByEmail("rahul@gmail.com"))
                .thenReturn(Optional.of(existingEmployee));

        assertThrows(
                DuplicateResourceException.class,
                () -> employeeService.createEmployee(request)
        );

        verify(employeeRepository).findByEmail("rahul@gmail.com");

        verify(employeeRepository, never()).save(any(Employee.class));
    }
}
