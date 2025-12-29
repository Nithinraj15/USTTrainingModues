package com.ust.nithin.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
@Entity
public class Address {
    @Id
    @GeneratedValue
    private Integer addressId;
    private String city;
    private String state;
    private String zipCode;
    @OneToOne
    @JoinColumn(name="stu_Id", nullable = false)
    @JsonIgnore
    private Student student;

    public Address(){}

    public Address(Integer addressId, String city, String state, String zipCode,Student student) {
        this.addressId = addressId;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
        
        this.student = student;
    }
    public Integer getAddressId() {
        return addressId;
    }

    public void setAddressId(Integer addressId) {
        this.addressId = addressId;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    
}
