package many.com.one.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import many.com.one.model.Department;
import many.com.one.model.Student;
import many.com.one.repository.DepartmentRepository;
import many.com.one.repository.StudentRepository;
@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepository dr;
    @Autowired
    private StudentRepository sr;

    public Department createDepartment(Department dept){
        return dr.save(dept);
    }

    public List<Department> getAllDepartment(){
        return dr.findAll();
    }
    
    public Department updateDepartment(Long Id, Department dept){
        Department depts = dr.findById(Id).orElse(null);
        depts.setName(dept.getName());
        if(depts.getStu()!=null){
        depts.setStu(dept.getStu());
        }
        dr.save(dept);
        return depts;
    } 

    public Department getDeptById(Long Id){
       return dr.findById(Id).orElse(null);
    }
    public Student addStudentToDepartment(Long Id, Student students){
        Department dept = dr.findById(Id).orElse(null);
        students.setDept(dept);
        return sr.save(students);
    }
    public void  deleteDepartment(Long Id){
        dr.deleteById(Id);
    }
}
