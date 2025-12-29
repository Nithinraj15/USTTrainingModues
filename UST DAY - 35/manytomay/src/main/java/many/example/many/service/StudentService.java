package many.example.many.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import many.example.many.model.Course;
import many.example.many.model.Student;
import many.example.many.repository.CourseRepository;
import many.example.many.repository.StudentRepository;

@Service
public class StudentService {
    @Autowired
    private StudentRepository sr;

    private CourseRepository cr;

    public Student createStudent(Student student){
        return sr.save(student);
    }
    public Student updateStudent(Student student, Long Id){
        if(sr.existsById(Id)){
            student.setId(Id);
            sr.save(student);
        }
        return null;
    }
    public List<Student> getAllStudent(){
        return sr.findAll();
    }
    public Student getById(Long id){
        return sr.findById(id).orElse(null);
    }
    public String deleteByIStudent(Long id){
         sr.deleteById(id);
         return "Deleted";
    }
    public void enrollStudentInCourse(Long studentId, Long courseId) {
        Student student = sr.findById(studentId).orElseThrow(() -> new RuntimeException("Student not found"));
        Course course = cr.findById(courseId).orElseThrow(() -> new RuntimeException("Course not found"));
        
        student.getCourses().add(course);
        course.getStudents().add(student);

        sr.save(student);
        cr.save(course);
    }
}
