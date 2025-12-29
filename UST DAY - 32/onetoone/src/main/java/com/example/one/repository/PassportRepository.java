package com.example.one.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.one.entity.Passport;
@Repository
public interface PassportRepository extends JpaRepository<Passport, Long>{
    
}
