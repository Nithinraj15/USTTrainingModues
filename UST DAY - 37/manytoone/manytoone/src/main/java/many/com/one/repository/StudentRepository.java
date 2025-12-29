package many.com.one.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import many.com.one.model.Student;
@Repository
public interface StudentRepository extends JpaRepository<Student, Long>{
}
