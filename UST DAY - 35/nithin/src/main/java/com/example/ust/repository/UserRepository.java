package com.example.ust.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ust.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByNameOrId(String name, Long Id);
    
}
