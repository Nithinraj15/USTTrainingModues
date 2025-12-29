package com.ust.nithin.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
@Entity
public class Courses {
    @Id
    @GeneratedValue
    private Integer courseId;
    private String courseName;
    private int credit;
    @ManyToOne(fetch=FetchType.EAGER)
    @JoinColumn(name="stu_Id", nullable = false)
    @JsonIgnore
    private Student students;

    public Courses(){}

    public Courses(Integer courseId, String courseName, int credit, Student students) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credit = credit;
        this.students = students;
    }

    public Integer getCourseId() {
        return courseId;
    }

    public void setCourseId(Integer courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
        this.credit = credit;
    }

    public Student getStudents() {
        return students;
    }

    public void setStudents(Student students) {
        this.students = students;
    }
    

}