package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.repository.StudentRepository;

@Service
public class StudentService {
    @Autowired
    private StudentRepository sr;

    public Student create(Student student){
        return sr.save(student);
    } 
    public List<Student> read() {
		return sr.findAll();
	}
    public Optional<Student> read(Long id){
        return sr.findById(id);
    }
    public Student update(Student student){
        return sr.save(student);
    }
    public void delete(Long id){
        sr.deleteById(id);
    }
	

}
