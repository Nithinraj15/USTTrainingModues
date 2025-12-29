package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService ss;

    @PostMapping
    public Student addStudent(@ RequestBody Student student){
        return ss.create(student);
    }
    @GetMapping
    public List<Student> retriveAllStudent(){
        return ss.read();
    }
    @GetMapping("/{id}")
    public Student findById(@PathVariable("id") Long id){
        Optional<Student> op = ss.read(id);
        if(op.isPresent()){
            return op.get();
        }
        return null;
    }
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable("id") Long id, @RequestBody Student student){
        return ss.update(student);
    }
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable("id") Long id){
        ss.delete(id);
    }
}
