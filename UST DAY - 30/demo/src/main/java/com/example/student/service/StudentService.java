package com.example.student.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.student.entity.Student;
import com.example.student.repository.StudentRepository;

@Service
public class StudentService {
    @Autowired
    private StudentRepository sr;

    public Student create(Student student){
       return sr.save(student);
    }
    public List<Student> read(){
        return sr.findAll();
    }
    public Optional<Student> read(Long Id){
        return sr.findById(Id);
    }
    public Student update(Student student){
        return sr.save(student);
    }
    public void delete(Long Id){
        sr.deleteById(Id);
    }
    public List<Student> findage(Integer age){
        return sr.findByAge(age);
    }
}
