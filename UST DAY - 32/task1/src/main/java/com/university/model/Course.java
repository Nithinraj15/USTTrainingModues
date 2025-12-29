package com.university.model;
import java.util.ArrayList;
import java.util.List;

public class Course {
    private String courseCode;
    private String title;
    private int credits;
    private Instructor instructor;  // Can be set later
    private List<Student> enrolledStudents;

    // Constructor initializes course details and an empty list of enrolled students
    public Course(String courseCode, String title, int credits) {
        this.courseCode = courseCode;
        this.title = title;
        this.credits = credits;
        this.enrolledStudents = new ArrayList<>();  // Initialize the list as empty
        this.instructor = null;  // Initially null, can be set later
    }

    // Alternative constructor that accepts an instructor
    public Course(String courseCode, String title, int credits, Instructor instructor) {
        this(courseCode, title, credits);
        setInstructor(instructor);  // Set instructor at the time of course creation
    }

    // Enroll a student in the course and update the student's enrolled courses list
    public void enrollStudent(Student student) {
        if (!enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
            // Ensure the student is added to the course's list
            student.enrollInCourse(this);
        }
    }

    // Set the instructor for this course and ensure bi-directional consistency
    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
        // Ensure the instructor's list of courses is updated
        if (instructor != null && !instructor.getCoursesTaught().contains(this)) {
            instructor.assignCourse(this);
        }
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getTitle() {
        return title;
    }

    public int getCredits() {
        return credits;
    }

    @Override
    public String toString() {
        return "Course{" +
               "courseCode='" + courseCode + '\'' +
               ", title='" + title + '\'' +
               ", credits=" + credits +
               ", instructor=" + (instructor != null ? instructor.getName() : "No instructor") +
               '}';
    }
}