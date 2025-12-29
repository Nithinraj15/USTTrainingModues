package many.example.many.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import many.example.many.model.Course;
import many.example.many.repository.CourseRepository;
@Service
public class CourseService{
    @Autowired
    private CourseRepository cr;

    public Course createCourse(Course course){
        return cr.save(course);
    }

    public Course updateCourse(Course course, Long Id){
        if(cr.existsById(Id)){
            course.setId(Id);
            cr.save(course);
        }
        return null;
    }

    public List<Course> getAllCourses(){
        return cr.findAll();
    }
    
    public Course getByIdcourse(Long id){
        return cr.findById(id).orElse(null);
    }
    
    public String deleteByIDCourse(Long id){
         cr.deleteById(id);
         return "Deleted";
    }
}