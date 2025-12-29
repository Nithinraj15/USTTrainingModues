package com.relation.one.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.relation.one.exception.InvalidIdException;
import com.relation.one.exception.ProductrAlreadyExistException;
import com.relation.one.model.Product;
import com.relation.one.service.ProductService;
@RestController
@RequestMapping("/pro")
public class ProductContoller {
     @Autowired
    private ProductService ps;

    @PostMapping("/createpro")
    public Product createCus(@RequestBody Product prod) throws ProductrAlreadyExistException{
       System.out.println(prod);
        return ps.create(prod);
    }
    @GetMapping
    public List<Product> displayAllCus(){
        return ps.displayAll();
    }
    @GetMapping("/{Id}")
    public Optional<Product> findByIdCus(@PathVariable("Id") Integer id) throws InvalidIdException{
        return ps.findById(id);
    }
    @PutMapping("/{Id}")
    public ResponseEntity<Product> updateCus(@PathVariable("Id") Integer id, @RequestBody Product prod) throws InvalidIdException{
       return ps.update(id, prod);
    }
    @DeleteMapping("/{Id}")
    public String deleteCos(@PathVariable("Id") Integer id){
        ps.delete(id);
        return "Deleted Product";
    }
}
