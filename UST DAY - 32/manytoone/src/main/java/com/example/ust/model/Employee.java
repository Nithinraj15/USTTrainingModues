package com.example.ust.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
@Entity
public class Employee {
    @Id
    @GeneratedValue
    private Long eId;
    private String eName;

    @ManyToOne
    @JoinColumn(name="departmentId",nullable = false)
    @JsonIgnore
    private Deparment department;

    public Employee(){}

    public Employee( Long eId, String eName, Deparment department) {
        this.department = department;
        this.eId = eId;
        this.eName = eName;
    }

    public Long geteId() {
        return eId;
    }

    public void seteId(Long eId) {
        this.eId = eId;
    }

    public String geteName() {
        return eName;
    }

    public void seteName(String eName) {
        this.eName = eName;
    }

    public Deparment getDepartment() {
        return department;
    }

    public void setDepartment(Deparment department) {
        this.department = department;
    }
    
    
}
