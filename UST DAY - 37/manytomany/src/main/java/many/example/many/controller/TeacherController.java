package many.example.many.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import many.example.many.model.Student;
import many.example.many.model.Teachers;
import many.example.many.service.TeacherService;

@RequestMapping("/teacher")
@RestController
public class TeacherController {
    @Autowired
    private TeacherService ts;
    @PostMapping("/stu")
    public ResponseEntity<Student> createorUpdateStudents(@RequestBody Student stu){
        Student stu1 = ts.createOrUpdateStudents(stu);
        return new ResponseEntity<>(stu1,HttpStatus.CREATED);
    }
    @PostMapping("/tea")
    public ResponseEntity<Teachers> createorUpdateTeachers(@RequestBody Teachers tea){
        Teachers teacher = ts.createOrUpdateTeacher(tea);
        return new ResponseEntity<>(teacher, HttpStatus.CREATED);
    }
    @GetMapping("/stu/{Id}")
    public ResponseEntity<Student> getAllStudents(@PathVariable Long Id){
        return new ResponseEntity<>(ts.getStudentById(Id).orElse(null), HttpStatus.ACCEPTED);
    }
    @GetMapping("/tea/{Id}")
    public ResponseEntity<Teachers> getAllTeachers(@PathVariable Long Id){
        return new ResponseEntity<>(ts.getTeachers(Id).orElse(null), HttpStatus.ACCEPTED);
    }
    @DeleteMapping("/tea/{Id}")
    public ResponseEntity<Void> deleteTeacherById(@PathVariable Long Id){
        ts.deleteTeachersById(Id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
       @DeleteMapping("/stu/{Id}")
    public ResponseEntity<Void> deleteStudentById(@PathVariable Long Id){
        ts.deleteStudentById(Id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @PutMapping("/{stuId}/{teId}")
    public ResponseEntity<Student> addTeachersToStudent(@PathVariable Long stuId, @PathVariable Long teId){
        Student stu = ts.addStudentToTeachers(stuId, teId);
        if(stu!=null){
            return ResponseEntity.ok(stu);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
