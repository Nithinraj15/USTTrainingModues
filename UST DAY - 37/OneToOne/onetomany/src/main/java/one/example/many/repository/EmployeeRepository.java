package one.example.many.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import one.example.many.model.Employee;
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>{
    
}
