package one.example.many.model;


import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Data
@NoArgsConstructor
public class Address {
    @Id
    @GeneratedValue
    private Long Id;
    private String street;
    private String city;
    private String district;

    @OneToOne
    @JoinColumn(name = "user_id")
    @JsonBackReference
    private Employee emp;
}
