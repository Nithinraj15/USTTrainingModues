package com.example.ust.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.ust.entity.Product;
import com.example.ust.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService ps;
    @PostMapping
    public Product addProd(@RequestBody Product product){
        return ps.create(product);
    }
    @GetMapping
    public List<Product> displayProd(){
        return ps.read();
    }
    @GetMapping("/{id}")
    public Product findById(@PathVariable("id") Long Id){
        Optional<Product> op = ps.read(Id);
        if(op.isPresent()){
            return op.get();
        }
        return null;
    }
    @PutMapping("/{id}")
    public Product updateProduct(@RequestParam Long Id, @RequestBody Product product){
        return ps.update(product);
    }
    @DeleteMapping("/{id}")
    public void deleteProd(@PathVariable("id") Long Id){
        ps.delete(Id);
    }
}
