package com.example.ust.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ust.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{
    
}