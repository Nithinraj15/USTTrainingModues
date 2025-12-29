package many.com.one.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import many.com.one.model.Department;
import many.com.one.model.Student;
import many.com.one.service.DepartmentService;

@RestController
@RequestMapping("/stu")
public class DepartmentController {
    @Autowired
    private DepartmentService ds;
    @PostMapping
    public ResponseEntity<Department> createDept(@RequestBody Department dept){
        ds.createDepartment(dept);
        return new ResponseEntity<>(dept, HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<Department>> dispalyAllDepartment(){
        return new ResponseEntity<>(ds.getAllDepartment(), HttpStatus.OK);
    }
    @GetMapping("/{Id}")
    public ResponseEntity<Department> getDeptById(@PathVariable Long Id){
        return new ResponseEntity<>(ds.getDeptById(Id), HttpStatus.ACCEPTED);
    }
    @PutMapping("/{Id}")
    public ResponseEntity<Student> addingDeptToStu(@RequestBody Student stu, @PathVariable Long Id){
        return new ResponseEntity<>(ds.addStudentToDepartment(Id, stu), HttpStatus.CREATED);
    }
    @DeleteMapping("/{Id}")
    public ResponseEntity<String> deleteDepartmentById(@PathVariable Long Id){
        ds.deleteDepartment(Id);
        return new ResponseEntity<>("Deleted", HttpStatus.NOT_FOUND);
    }
    @PutMapping("/update/{Id}")
    public ResponseEntity<Department> updateDepartment(@PathVariable Long Id, @RequestBody Department dept){
        return new ResponseEntity<>(ds.updateDepartment(Id, dept), HttpStatus.ACCEPTED);
    }
}
