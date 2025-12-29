package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Student")
public class Student {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private Long Id;
    private String name;
    private Double average;
    private Integer age;
    private String Department;
    public Student(){}
    public Student(Long id, String name, Double average, Integer age) {
        this.Id = id;
        this.name = name;
        this.average = average;
        this.age = age;
    }
     public Student(String name, Double average, Integer age) {
        this.name = name;
        this.average = average;
        this.age = age;
    }
    public Long getId() {
        return Id;
    }
    public void setId(Long id) {
        Id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Double getAverage() {
        return average;
    }
    public void setAverage(Double average) {
        this.average = average;
    }
    public Integer getAge() {
        return age;
    }
    public void setAge(Integer age) {
        this.age = age;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Student{");
        sb.append("Id=").append(Id);
        sb.append(", name=").append(name);
        sb.append(", average=").append(average);
        sb.append(", age=").append(age);
        sb.append('}');
        return sb.toString();
    }
    
}
