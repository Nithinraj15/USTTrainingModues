package many.example.many.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import many.example.many.model.Course;
import many.example.many.service.CourseService;

@RestController
@RequestMapping("/course")
public class CourseController {
    @Autowired
    private CourseService cs;

    @PostMapping
    public Course createCourses(@RequestBody Course course){
        return cs.createCourse(course);
    }

    @GetMapping
    public List<Course> getAllCourses(){
        return cs.getAllCourses();
    }

    @GetMapping("/{id}")
    public Course getByCourseId (@PathVariable Long Id){
        return cs.getByIdcourse(Id);
    }

    @PutMapping("/{id}")
    public Course updateCourses(@PathVariable Long Id, @RequestBody Course cou){
        return cs.updateCourse(cou, Id);
    }

    @DeleteMapping("/{id}")
    public String DeleteStudents(@PathVariable Long id){
        return cs.deleteByIDCourse(id);
    }

    
}
