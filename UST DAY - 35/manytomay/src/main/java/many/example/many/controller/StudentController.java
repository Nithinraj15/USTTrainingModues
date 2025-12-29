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
import many.example.many.model.Student;
import many.example.many.service.StudentService;

@RequestMapping("/student")
@RestController
public class StudentController {
    @Autowired
    private StudentService ss;

    @PostMapping
    public Student createStudents(@RequestBody Student stu){
        return ss.createStudent(stu);
    }

    @GetMapping
    public List<Student> getAllStudents(){
        return ss.getAllStudent();
    }

    @GetMapping("/{id}")
    public Student getByStudentId (@PathVariable Long Id){
        return ss.getById(Id);
    }

    @PutMapping("/{id}")
    public Student updateStudents(@PathVariable Long Id, @RequestBody Student stu){
        return ss.updateStudent(stu, Id);
    }

    @DeleteMapping("/{id}")
    public String DeleteStudents(@PathVariable Long id){
        return ss.deleteByIStudent(id);
    }
    @PostMapping("/{studentId}/enroll/{courseId}")
    public String enrollStudentInCourse(@PathVariable Long studentId, @PathVariable Long courseId) {
        ss.enrollStudentInCourse(studentId, courseId);
        return "Student enrolled in the course successfully!";
    }
}
