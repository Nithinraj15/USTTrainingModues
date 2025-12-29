package com.ust.nithin.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.ust.nithin.model.Address;
import com.ust.nithin.model.Courses;
import com.ust.nithin.model.Student;
import com.ust.nithin.repository.AddressRepository;
import com.ust.nithin.repository.CourseRepository;
import com.ust.nithin.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private AddressRepository addressRepo;

    @Autowired
    private CourseRepository courseRepo;

   public Student createStudent(Student student) {
    if (student.getAddress() != null) {
        Address address = student.getAddress();
        address.setStudent(student); 
        addressRepo.save(address); 
    }
    if (student.getCourses() != null && !student.getCourses().isEmpty()) {
        for (Courses course : student.getCourses()) {
            course.setStudents(student);
            courseRepo.save(course); 
        }
    }
    return studentRepo.save(student);
}


    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    public Optional<Student> getStudentById(Integer id) {
        return studentRepo.findById(id);
    }

    public Student updateStudent(Integer id, Student updatedStudent) {
        return studentRepo.findById(id).map(student -> {
            student.setName(updatedStudent.getName());
            student.setAge(updatedStudent.getAge());
            student.setAddress(updatedStudent.getAddress());
            student.setCourses(updatedStudent.getCourses());
            return studentRepo.save(student);
        }).orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public void deleteStudent(Integer id) {
        studentRepo.deleteById(id);
    }

    public Student addAddressToStudent(Integer studentId, Address address) {
        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        address.setStudent(student);
        student.setAddress(address);
        addressRepo.save(address);
        return studentRepo.save(student);
    }

    public Student addCourseToStudent(Integer studentId, Integer courseId) {
        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Courses course = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        course.setStudents(student);
        courseRepo.save(course);
        student.getCourses().add(course);
        return studentRepo.save(student);
    }
    public Page<Student> getPagination(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        return studentRepo.findAll(pageable);
    }
    public Page<Student> getPaginationWithsort(int page, int size, String sortBy){
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return studentRepo.findAll(pageable);
    }
    public Page<Student> getPaginationOrder(int page, int size, String sortBy, String direction){
        Sort sort = direction.equalsIgnoreCase(direction)?Sort.by(sortBy).ascending(): Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page,size,sort);
        return studentRepo.findAll(pageable);
    }
}

