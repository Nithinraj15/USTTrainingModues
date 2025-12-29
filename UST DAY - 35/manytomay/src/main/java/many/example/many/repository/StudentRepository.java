package many.example.many.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import many.example.many.model.Student;
@Repository
public interface  StudentRepository extends JpaRepository<Student, Long> {
    
}
