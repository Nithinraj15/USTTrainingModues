package com.relation.one.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.relation.one.exception.InvalidIdException;
import com.relation.one.model.costumer;
import com.relation.one.repository.CostumerRepository;

@Service
public class CostumerService {
    @Autowired
    private CostumerRepository cr;

    public costumer create(costumer cost) //throws CustumerAlreadyExistException
    {
        // if(cost.getId() != null){
        //     throw new CustumerAlreadyExistException("Already found you cannot add");
        // }
        return cr.save(cost);
    }
    public List<costumer> displayAll(){
        return cr.findAll();
    }
    public Optional<costumer> findById(Integer Id) throws InvalidIdException{
        if(Id == null){
            throw new InvalidIdException("Id not Found");
        }
       return cr.findById(Id);
    }
    public ResponseEntity<costumer> update(Integer id, costumer cost) throws InvalidIdException{
        if(!cr.existsById(id)){
            throw new InvalidIdException("Invalid Customer ID: " + id);
        }
            return ResponseEntity.ok(cr.save(cost));
    }
    public void delete(Integer Id){ 
        cr.deleteById(Id);
    }
}
