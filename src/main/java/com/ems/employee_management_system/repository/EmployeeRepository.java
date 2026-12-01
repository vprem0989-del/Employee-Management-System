
package com.ems.employee_management_system.repository;

import com.ems.employee_management_system.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Find employee by email
    Optional<Employee> findByEmail(String email);

    // Find employees by department ID
    List<Employee> findByDepartmentId(Long departmentId);

    // Search employees by first name
    List<Employee> findByFirstNameContainingIgnoreCase(String firstName);

    // Find employees by status
    List<Employee> findByStatusIgnoreCase(String status);


    // Combined employee search and filtering
    @Query("SELECT e FROM Employee e WHERE " +
            "(:firstName IS NULL OR LOWER(e.firstName) LIKE LOWER(CONCAT('%', :firstName, '%'))) AND " +
            "(:status IS NULL OR LOWER(e.status) = LOWER(:status)) AND " +
            "(:departmentId IS NULL OR e.department.id = :departmentId)")
    Page<Employee> filterEmployees(
            @Param("firstName") String firstName,
            @Param("status") String status,
            @Param("departmentId") Long departmentId,
            Pageable pageable);

}
