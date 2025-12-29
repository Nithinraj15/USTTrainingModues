package many.example.many.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import many.example.many.model.Teachers;

@Repository
public interface  TeacherRepository extends JpaRepository<Teachers, Long>{
    }
