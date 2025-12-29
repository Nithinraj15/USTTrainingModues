package com.example.ust.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table 
public class Product {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private Long Id;
    private String name;
    private String category;
    private Integer quantity;
    public Product() {
    }
    public Product(Long Id,String name,Integer quantity, String category) {
        this.Id = Id;
        this.quantity = quantity;
        this.category = category;
        this.name = name;
    }
     public Product(String name,Integer quantity, String category) {
        this.quantity = quantity;
        this.category = category;
        this.name = name;
    }
    public Long getId() {
        return Id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setId(Long Id) {
        this.Id = Id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Product [Id=" + Id + ", name=" + name + ", category=" + category + ", Quantity=" + quantity + "]";
    }


}
