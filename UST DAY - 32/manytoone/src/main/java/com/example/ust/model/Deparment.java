package com.example.ust.model;

import java.util.List;
import java.util.ArrayList;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Deparment {
    @Id
    @GeneratedValue
    private Long dId;
    private String dName;

    @OneToMany(mappedBy="department",cascade = CascadeType.ALL)
    private List<Employee> employee = new ArrayList<>();

    public Deparment(){
    }

    public Deparment(Long dId, String dName, List<Employee> employee) {
        this.dId = dId;
        this.dName = dName;
        this.employee = employee;
    }

    public Long getdId() {
        return dId;
    }

    public void setdId(Long dId) {
        this.dId = dId;
    }

    public String getdName() {
        return dName;
    }

    public void setdName(String dName) {
        this.dName = dName;
    }

    public List<Employee> getEmployee() {
        return employee;
    }

    public void setEmployee(List<Employee> employee) {
        this.employee = employee;
    }
}
