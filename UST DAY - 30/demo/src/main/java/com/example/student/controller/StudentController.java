package com.example.student.controller;

import java.util.List;
import java.util.Optional;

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

import com.example.student.entity.Student;
import com.example.student.service.StudentService;


@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService ss;
    @PostMapping
    public ResponseEntity<Student> addStudent(@RequestBody Student student){
        ResponseEntity<Student> rs = new ResponseEntity<>(ss.create(student), HttpStatus.CREATED);
        return rs;
    }
    @GetMapping
    public List<Student> displayStudents(){
        return ss.read();
    }
    @GetMapping("/{Id}")
    public Student displayStudentsById(@PathVariable ("Id") Long rollNo){
        Optional<Student>op = ss.read(rollNo);
        if(op.isPresent()){
        return op.get();}
        return null;
    }
    @PutMapping("/{Id}")
    public ResponseEntity<Student> updateStudent(@RequestBody Student student, @PathVariable("Id") Long rollNo){
        if(ss.read(rollNo).isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(ss.update(student));
    }
    @DeleteMapping("/{Id}")
    public void deleteStudent(@PathVariable ("Id") Long Id){
        ss.delete(Id);
    }
    @GetMapping("/age/{age}")
    public ResponseEntity<List<Student>> getAge(@PathVariable("age") Integer age) {
        return ResponseEntity.ok(ss.findage(age));
    }
}