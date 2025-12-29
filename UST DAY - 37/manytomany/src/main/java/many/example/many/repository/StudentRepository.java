package many.example.many.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import many.example.many.model.Student;

@Repository
public interface  StudentRepository extends JpaRepository<Student, Long>{
    @Query("select s from Student s where s.name = :name")
    List<Student> findByName (@Param("name") String name);
}
