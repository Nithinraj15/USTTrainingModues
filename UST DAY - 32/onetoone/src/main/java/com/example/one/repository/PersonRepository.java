package com.example.one.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.one.entity.Person;
@Repository
public interface PersonRepository extends JpaRepository<Person, Long>{

    public Person findAllById(Long id);
    
}
