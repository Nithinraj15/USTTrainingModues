package com.ust.nithin.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity

public class Student {
    @Id
    @GeneratedValue
    private Integer studentId;
    private String name;
    private int age;
    @OneToOne(mappedBy="student",cascade=CascadeType.ALL)
    private Address address;
    @OneToMany(mappedBy="students",cascade=CascadeType.ALL)
    private List<Courses> courses;

    public Student(){}

    public Student(Integer studentId, String name, int age, List<Courses> courses, Address address ) {
        this.address = address;
        this.age = age;
        this.courses = courses;
        this.name = name;
        this.studentId = studentId;
    }

    public Integer getStudentId() {
        return studentId;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public List<Courses> getCourses() {
        return courses;
    }

    public void setCourses(List<Courses> courses) {
        this.courses = courses;
    }

    
}