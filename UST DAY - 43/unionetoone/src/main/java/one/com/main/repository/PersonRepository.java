package one.com.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import one.com.main.model.Person;
@Repository
public interface  PersonRepository extends JpaRepository<Person, Long> {
    
}
