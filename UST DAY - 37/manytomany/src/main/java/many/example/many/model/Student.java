package many.example.many.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Student {
    @Id
    @GeneratedValue
    private Long Id;
    private String name;
    private String email;
    @ManyToMany

    @JoinTable(name = "Student_Teachers", 
    joinColumns = @JoinColumn(name="student_Id"),
    inverseJoinColumns=@JoinColumn(name="teacher_Id"))
    @JsonIgnore
    private List<Teachers> teachers;


}
