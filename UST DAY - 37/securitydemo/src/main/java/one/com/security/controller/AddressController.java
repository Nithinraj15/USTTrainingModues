package one.com.security.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import one.com.security.model.Employee;
import one.com.security.service.AddressService;

@RequestMapping("/emp")
@RestController
public class AddressController {
    @Autowired
    private AddressService as;

    @PostMapping
    public Employee CreateEmployee(@RequestBody Employee emp){
        System.out.println(emp.getName());
        return as.createEmployee(emp);
    }

    @GetMapping("/all")
    public List<Employee> GetAllEmployee(){
        return as.getEmployee();
    }

    @GetMapping("/{Id}/byid")
    public Optional<Employee> getEmployeeByIDS(@PathVariable("Id") Long Id){
        return as.getEmployeeById(Id);
    }

    @PutMapping("/{Id}/update")
    public Employee updateEmployees(@PathVariable Long Id, @RequestBody Employee emp){
        return as.updateEmployee(Id, emp);
    }

    @DeleteMapping("/{Id}/delete")
    public String deleteEmployee(@PathVariable Long Id){
        as.deleteEmployee(Id);
        return "Deleted Employee";
    }
}
