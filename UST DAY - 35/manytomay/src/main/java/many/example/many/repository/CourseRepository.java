package many.example.many.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import many.example.many.model.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

}
