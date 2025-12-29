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

import com.relation.one.exception.CustumerAlreadyExistException;
import com.relation.one.exception.InvalidIdException;
import com.relation.one.model.costumer;
import com.relation.one.service.CostumerService;

@RestController
@RequestMapping("/cons")
public class CostumerController {
    @Autowired
    private CostumerService cs;

    @PostMapping
    public costumer createCus(@RequestBody costumer cost) throws CustumerAlreadyExistException{
        return cs.create(cost);
    }
    @GetMapping
    public List<costumer> displayAllCus(){
        return cs.displayAll();
    }
    @GetMapping("/{Id}")
    public Optional<costumer> findByIdCus(@PathVariable("Id") Integer id) throws InvalidIdException{
        return cs.findById(id);
    }
    @PutMapping("/{Id}")
    public ResponseEntity<costumer> updateCus(@PathVariable("Id") Integer id, @RequestBody costumer cost) throws InvalidIdException{
       return cs.update(id, cost);
    }
    @DeleteMapping("/{Id}")
    public String deleteCos(@PathVariable("Id") Integer id){
        cs.delete(id);
        return "Deleted Custumer";
    }
}
