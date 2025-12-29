package many.example.many.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import many.example.many.model.Student;
import many.example.many.model.Teachers;
import many.example.many.repository.StudentRepository;
import many.example.many.repository.TeacherRepository;

@Service
public class TeacherService {

    @Autowired
    private TeacherRepository tr;

    @Autowired
    private StudentRepository sr;
    public Teachers createOrUpdateTeacher(Teachers teacher){
        if(teacher.getId()!=null){
        Teachers exTeachers = tr.findById(teacher.getId()).orElse(null);
        exTeachers.setId(teacher.getId());
        exTeachers.setName(teacher.getName());
        exTeachers.setEmail(teacher.getEmail());
        return tr.save(exTeachers);
        }else{
            return tr.save(teacher);
        }
    }

    public Student createOrUpdateStudents(Student stu){
        if(stu.getId()!=null){
            Student exStu = sr.findById(stu.getId()).orElse(null);
            exStu.setId(stu.getId());
            exStu.setName(stu.getName());
            exStu.setEmail(stu.getEmail());
            return sr.save(exStu);
        }
        else{
            return sr.save(stu);
        }
    }
    
    public Optional<Student> getStudentById(Long Id){
        return sr.findById(Id);
    }

    public Optional<Teachers> getTeachers(Long Id){
        return tr.findById(Id);
    }

    public void deleteStudentById(Long Id){
        sr.deleteById(Id);
    }

    public void deleteTeachersById(Long Id){
        tr.deleteById(Id);
    }

    public Student addStudentToTeachers (Long stuId, Long cId){
        Optional<Student> sop = sr.findById(stuId);
        Optional<Teachers> top = tr.findById(cId);

        if(sop.isPresent() && top.isPresent()){
            Student stu = sop.get();
            Teachers tea = top.get();
            stu.getTeachers().add(tea);
            tea.getStudents().add(stu);
            return sr.save(stu);
        }
        return null;
    }
    
}


