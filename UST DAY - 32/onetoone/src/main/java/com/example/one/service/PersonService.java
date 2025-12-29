package com.example.one.service;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.one.entity.Passport;
import com.example.one.entity.Person;
import com.example.one.repository.PassportRepository;
import com.example.one.repository.PersonRepository;

@Service
public class PersonService {

    @Autowired
    private PersonRepository personRepository;
    @Autowired
    private PassportRepository passportRepository;


    public Person savePersonWithPassport(Person person, Passport passport) {
        passport.setPerson(person);
        person.setPassport(passport);
        personRepository.save(person);  // Saves both Person and Passport (due to CascadeType.ALL)
        return person;
    }

    public Optional<Person> getPerson(Long id) { 
        return personRepository.findById(id);
    }
}