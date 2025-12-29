package com.relation.one.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.relation.one.exception.InvalidIdException;
import com.relation.one.exception.ProductrAlreadyExistException;
import com.relation.one.model.Product;
import com.relation.one.repository.ProductRepository;
@Service
public class ProductService {
    @Autowired
    private ProductRepository pr;

    public Product create(Product post) throws ProductrAlreadyExistException{
        return pr.save(post);
    }
    public List<Product> displayAll(){
        return pr.findAll();
    }
    public Optional<Product> findById(Integer Id) throws InvalidIdException{
        if(Id == null){
            throw new InvalidIdException("Id not Found");
        }
       return pr.findById(Id);
    }
    public ResponseEntity<Product> update(Integer Id,Product post) throws InvalidIdException{
        Optional<Product> i = findById(Id);
        if(i.isPresent()){
            post.setProductId(Id);
            return ResponseEntity.ok(pr.save(post));
        }
        return null;
    }
    public void delete(Integer Id){ 
        pr.deleteById(Id);
    }
}

