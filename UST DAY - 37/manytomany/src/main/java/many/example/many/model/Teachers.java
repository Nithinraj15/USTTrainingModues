package many.example.many.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Teachers {
    @Id
    @GeneratedValue
    private Long Id;
    private String name;
    private String email;
    @ManyToMany(cascade=CascadeType.ALL)
    private List<Student> students;
}
