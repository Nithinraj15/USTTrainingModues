package one.com.main.service;

import java.util.List;

import org.springframework.stereotype.Service;

import one.com.main.model.Passport;
import one.com.main.model.Person;
import one.com.main.repository.PersonRepository;

@Service
public class PersonService {
    
    private PersonRepository pr;

    public PersonService(PersonRepository pr){
        this.pr = pr;
    }

    public Person CreatePerson(Person person){
        Passport passport =  new Passport();
        passport.setNumber(person.getPassport().getNumber());
        person.setPassport(passport);
        return pr.save(person);
    }

    public List<Person> getAllPerson(){
        return pr.findAll();
    }

    public Person getPersonById(Long Id){
        return pr.findById(Id).orElse(null);
    }

    public Person updatePerson(Person person){
        Person oldPerson = getPersonById(person.getId());
        if(oldPerson!=null){
            oldPerson.setName(person.getName());
            oldPerson.setEmailId(person.getEmailId());
            oldPerson.setPhoneNumber(person.getPhoneNumber());
            if(oldPerson.getPassport()!=null){
                oldPerson.setPassport(person.getPassport());
            }
        }
        return pr.save(oldPerson);
    }

    public boolean deletePerson(Long Id){
        if(pr.existsById(Id)){
            pr.deleteById(Id);
            return true;
        }else{
            return false;
        }
    }
}