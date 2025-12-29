package src.main;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;



class EmployeeFilterSort {
 public static void main(String[] args) {
    List<Employee>employees = new ArrayList<>();
    List<Employee> result = employees.stream()
                .filter(emp -> emp.getSalary() > 40000)
                .sorted(Comparator.comparing(Employee::getName))
                .toList();
    }
}
