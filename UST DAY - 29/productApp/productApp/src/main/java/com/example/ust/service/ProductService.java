package com.example.ust.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ust.entity.Product;
import com.example.ust.repository.ProductRepository;

@Service
public class ProductService{
    @Autowired
    private ProductRepository pr;
    public Product create(Product product){
        return pr.save(product);
    }
    public Product update(Product product){
        return pr.save(product);
    }
    public List<Product> read(){
        return pr.findAll();
    }
    public Optional<Product> read(Long Id){
        return pr.findById(Id);
    }
    public void delete(Long Id){
        pr.deleteById(Id);
    }
}