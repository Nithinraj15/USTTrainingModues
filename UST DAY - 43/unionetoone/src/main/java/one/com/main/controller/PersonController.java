package one.com.main.controller;

import java.util.List;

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

import one.com.main.model.Person;
import one.com.main.service.PersonService;

@RequestMapping("/api")
@RestController
public class PersonController {
    
    private PersonService ps;

    public PersonController(PersonService ps){
        this.ps=ps;
    }
    @PostMapping
    public ResponseEntity<Person> createPersons(@RequestBody Person person){
        Person newPerson = ps.CreatePerson(person);
        return ResponseEntity.status(HttpStatus.CREATED).body(newPerson);
    }

    @GetMapping
    public ResponseEntity<List<Person>> getAllPersons(){
        return ResponseEntity.ok().body(ps.getAllPerson());
    }

    @DeleteMapping("/{Id}")
    public ResponseEntity<Void> DeletePersonById(@PathVariable Long Id){
        ps.deletePerson(Id);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
    @GetMapping("/{Id}")
    public ResponseEntity<Person> getPersonByIds(@PathVariable Long Id){
        Person person = ps.getPersonById(Id);
        if(person != null){
            return ResponseEntity.status(HttpStatus.OK).body(person);
        }else
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
    @PutMapping
    public ResponseEntity<Person> updatePerson(@RequestBody Person person){
        return ResponseEntity.ok().body(ps.updatePerson(person));
    }
}
