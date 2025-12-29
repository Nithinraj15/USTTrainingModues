package com.example.student.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "StudentTable")
@Data
@NoArgsConstructor
public class Student {
   @Id
   @GeneratedValue
   @Column(name="RollNo")
   private Long rollNo;
   @Column(name="Name")
   private String name;
   @Column(name="EMailId")
   private String emailId;
   @Column(name="Age")
   private Integer age;
   @Column(name="Skill")
   private String skill;
}
