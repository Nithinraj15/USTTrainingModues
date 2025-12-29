package com.example.ust.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ust.dto.DepartmentEmployeeDto;
import com.example.ust.model.Deparment;
import com.example.ust.model.Employee;
import com.example.ust.repository.DepartmentRepository;
import com.example.ust.repository.EmployeeRepository;

@RestController
@RequestMapping("/emp")
public class EmployeeController {
    @Autowired
    private DepartmentRepository dr;
    @Autowired
    private EmployeeRepository er;


    @PostMapping("/create")
public ResponseEntity<Employee> createRepo(@RequestBody DepartmentEmployeeDto dto) {
    if (dto.getEmp() == null || dto.getDept() == null) {
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    Employee emp = dto.getEmp();
    Deparment dept = dto.getDept();

    try {
        dr.save(dept);
        emp.setDepartment(dept);
        Employee employeeSaved = er.save(emp);
        return new ResponseEntity<>(employeeSaved, HttpStatus.CREATED);
    } catch (Exception e) {
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

}
