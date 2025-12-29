package com.university.app;

import com.university.model.Course;
import com.university.model.Instructor;
import com.university.model.Student;

public class UniversityApp {
    public static void main(String[] args) {
        System.out.println("University Management System Application\n");

        Instructor instructor1 = new Instructor("Dr. Smith");
        Instructor instructor2 = new Instructor("Prof. Johnson");

        Student student1 = new Student("Alice");
        Student student2 = new Student("Bob");
        Student student3 = new Student("Charlie");

        Course course1 = new Course("CS101", "Intro to Computer Science", 3, instructor1);
        Course course2 = new Course("MATH201", "Calculus II", 4, instructor2);
        Course course3 = new Course("ENG301", "Advanced English", 2, null); 

        instructor1.assignCourse(course1);  
        instructor2.assignCourse(course2);
        instructor2.assignCourse(course3); 

        course1.enrollStudent(student1);
        course1.enrollStudent(student2);

        student3.enrollInCourse(course1); 

        course2.enrollStudent(student1);
        course3.enrollStudent(student2);
        course3.enrollStudent(student3);

        System.out.println("\n--- Instructor and Courses ---");
        System.out.println(instructor1.getName() + " teaches: " + instructor1.getCoursesTaught());
        System.out.println(instructor2.getName() + " teaches: " + instructor2.getCoursesTaught());

        System.out.println("\n--- Students Enrolled in Courses ---");
        System.out.println("Students in " + course1.getTitle() + ": " + course1.getEnrolledStudents());
        System.out.println("Students in " + course2.getTitle() + ": " + course2.getEnrolledStudents());
        System.out.println("Students in " + course3.getTitle() + ": " + course3.getEnrolledStudents());

        System.out.println("\n--- Courses Each Student Is Taking ---");
        System.out.println(student1.getName() + " enrolled in: " + student1.getEnrolledCourses());
        System.out.println(student2.getName() + " enrolled in: " + student2.getEnrolledCourses());
        System.out.println(student3.getName() + " enrolled in: " + student3.getEnrolledCourses());
    }
}

