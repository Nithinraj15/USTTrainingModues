package many.com.one.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Department {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private Long dId;
    private String name;
    @OneToMany(mappedBy="dept", cascade=CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Student> stu;
}
