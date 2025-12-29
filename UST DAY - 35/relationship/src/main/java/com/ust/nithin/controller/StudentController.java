package com.ust.nithin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ust.nithin.model.Address;
import com.ust.nithin.model.Student;
import com.ust.nithin.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentService.createStudent(student);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Integer id) {
        return studentService.getStudentById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Integer id, @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Integer id) {
        studentService.deleteStudent(id);
    }

    @PostMapping("/{id}/address")
    public Student addAddress(@PathVariable Integer id, @RequestBody Address address) {
        return studentService.addAddressToStudent(id, address);
    }

    @PostMapping("/{id}/courses")
    public Student addCourse(@PathVariable Integer stuId, @PathVariable Integer courseId) {
        return studentService.addCourseToStudent(stuId, courseId);
    }

    @GetMapping("/pages")
    public Page<Student> getPage(@RequestParam int page, @RequestParam int size){
        return studentService.getPagination(page, size);
    }

    @GetMapping("/pagesSort")
    public Page<Student> getPagesort(@RequestParam int page, @RequestParam int size, @RequestParam String sortBy){
        return studentService.getPaginationWithsort(page, size, sortBy);
    }
    
    @GetMapping("/pagesSortdir")
    public Page<Student> getPageSortDir(@RequestParam int page, @RequestParam int size, @RequestParam String sortBy, @RequestParam String direction){
        return studentService.getPaginationOrder(page, size, sortBy, direction);
    }
}
