package com.example.many.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.many.model.Author;
import com.example.many.service.AuthorService;

@RestController
@RequestMapping("api/author")
public class AuthorController {
   
    @Autowired
    private AuthorService as;

    
    @PostMapping("/author")
    public ResponseEntity<Author> createAuthors(@RequestBody Author authors){
        Author author = as.createAuthor(authors);
        return new ResponseEntity<>(author, HttpStatus.CREATED);
    }

    @GetMapping("/getAuthor")
    public ResponseEntity<List<Author>> getAllAuthors(){
        List<Author> author = as.getAllAuthor();
        if(author.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(author);
    }
    @GetMapping("/getAuthor/{Id}")
    public ResponseEntity<Author> getAuthorByIds(@PathVariable Long Id){
        return ResponseEntity.ok(as.getAuthorById(Id));
    }

    
    @PutMapping("/UpdateAuthor")
    public ResponseEntity<Author> updateAuthors(@RequestBody Author author){
        Author updateAuthor = as.updateAuthor(author);
        if(updateAuthor!=null){
        return new ResponseEntity<>(updateAuthor, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(updateAuthor,HttpStatus.ACCEPTED);
        }
    }
   
    @DeleteMapping("/DeleteAuthor/{Id}")
    public ResponseEntity<HttpStatus> deleteAuthors(@PathVariable Long Id){
        as.deleteAuthorById(Id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

//    public ResponseEntity<List<Author>> getAuthorByName(@PathVariable String name){
//     List<Author> old = as.findByNames(name);
//     return new ResponseEntity<>(old,HttpStatus.ACCEPTED);
//    }
    
 
}