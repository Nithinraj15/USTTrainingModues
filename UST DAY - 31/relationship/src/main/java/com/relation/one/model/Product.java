package com.relation.one.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
@Entity
@Data
@NoArgsConstructor
@ToString
public class Product {
    @Id
    private Integer productId;
    private String productName;
    private Double productPrice;
    private String Category;
    @ManyToOne
    private costumer customer;
}
