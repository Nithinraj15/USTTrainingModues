package com.example.ust.dto;

import com.example.ust.model.Deparment;
import com.example.ust.model.Employee;

public class DepartmentEmployeeDto {
    private Deparment dept;
    private Employee emp;

    // Getters and setters
    public Deparment getDept() {
        return dept;
    }

    public void setDept(Deparment dept) {
        this.dept = dept;
    }

    public Employee getEmp() {
        return emp;
    }

    public void setEmp(Employee emp) {
        this.emp = emp;
    }
}
