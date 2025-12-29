package one.com.security.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import one.com.security.model.Employee;
import one.com.security.repository.EmployeeRepository;


@Service
public class AddressService{
  
    @Autowired
    private EmployeeRepository er;

   public Employee createEmployee(Employee emp){
     if(emp.getAddress()!=null){
        //  emp.setAddress(address); if we give thid the emp knows address but the address does not know 
        // the employee who belongs it
          emp.getAddress().setEmp(emp);
     }
        return er.save(emp);
   }

   public List<Employee> getEmployee(){
     return er.findAll();
   }

   public Optional<Employee> getEmployeeById(Long Id){
     return er.findById(Id);
   }

   public Employee updateEmployee(Long Id, Employee emp){
     Employee eEmp = er.findById(Id).orElseThrow(() -> new RuntimeException("Not Found Id"));
     eEmp.setName(emp.getName());
     eEmp.setEmail(emp.getEmail());
     if(emp.getAddress()!=null){
     eEmp.setAddress(emp.getAddress());
     }
     return er.save(emp);
   }

   public String deleteEmployee(Long Id){
     er.deleteById(Id);
     return "Deleted";
   }
}