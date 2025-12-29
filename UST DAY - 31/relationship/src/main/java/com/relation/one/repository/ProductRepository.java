package com.relation.one.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.relation.one.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer>{
    
}
