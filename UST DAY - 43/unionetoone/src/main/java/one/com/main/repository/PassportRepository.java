package one.com.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import one.com.main.model.Passport;
@Repository
public interface  PassportRepository extends JpaRepository<Passport, Long> {
    
}
