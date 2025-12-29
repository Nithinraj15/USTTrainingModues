package com.relation.one.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class costumer {
    @Id
    private Integer id;
    private String name;
    private String email;
    @OneToMany(mappedBy ="customer")
    private List<Product> products;
}
