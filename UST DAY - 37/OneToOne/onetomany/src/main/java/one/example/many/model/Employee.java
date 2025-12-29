package one.example.many.model;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Employee {
    @Id
    @GeneratedValue
    private Long Id;
    private String name;
    private String email;
    @OneToOne(mappedBy="emp", optional=true, cascade=CascadeType.ALL)
    @JsonManagedReference
    private Address address;

    public Employee(){}
    public Employee(Long id, String name, String email, Address address) {
        Id = id;
        this.name = name;
        this.email = email;
        this.address = address;
    }
    public Employee(String name, String email, Address address) {
        
        this.name = name;
        this.email = email;
        this.address = address;
    }
    public Long getId() {
        return Id;
    }
    public void setId(Long id) {
        Id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public Address getAddress() {
        return address;
    }
    public void setAddress(Address address) {
        this.address = address;
    } 

   
}
