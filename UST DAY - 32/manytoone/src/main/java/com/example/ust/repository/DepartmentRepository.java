package com.example.ust.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ust.model.Deparment;

public interface DepartmentRepository extends JpaRepository<Deparment, Long>{
    
}