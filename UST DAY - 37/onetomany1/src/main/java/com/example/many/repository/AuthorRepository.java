package com.example.many.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.many.model.Author;


public interface AuthorRepository extends JpaRepository<Author, Long>{

}
