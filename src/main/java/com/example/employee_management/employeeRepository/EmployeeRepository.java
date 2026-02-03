package com.example.employee_management.employeeRepository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.employee_management.modal.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
     
    @Query(value = "SELECT CONCAT('EMP', LPAD(IFNULL(MAX(id) + 1, 1), 3, '0')) FROM employee", nativeQuery = true)
    String generateEmployeeCode();
    
    boolean existsByEmail(String email);
    
    public Optional<Employee> findByEmail(String email);
    }
