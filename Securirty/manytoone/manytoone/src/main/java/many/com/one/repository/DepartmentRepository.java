package many.com.one.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import many.com.one.model.Department;
@Repository
public interface  DepartmentRepository extends JpaRepository<Department, Long>{
    
    
}
