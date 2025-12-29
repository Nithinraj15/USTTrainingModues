package src.main;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class EmployeeFilterSortTest {

    @Test
    public void testFilterAndSort_SizeAndNames() {
        List<Employee> employees = Arrays.asList(
                new Employee(101, "Nithin", 45000),
                new Employee(102, "Arun", 38000),
                new Employee(103, "Kavin", 52000),
                new Employee(104, "Bala", 25000),
                new Employee(105, "Dinesh", 60000),
                new Employee(106, "Merlin", 30000),
                new Employee(107, "Ravi", 42000)
        );

        List<Employee> result = EmployeeFilterSort.filterAndSort(employees);

        // 1️⃣ Check list size
        assertEquals(4, result.size(), "Filtered list size should be 4");

        // 2️⃣ Check names in correct alphabetical order
        assertEquals("Dinesh", result.get(0).getName());
        assertEquals("Kavin", result.get(1).getName());
        assertEquals("Nithin", result.get(2).getName());
        assertEquals("Ravi", result.get(3).getName());
    }

    @Test
    public void testMethodUsesStream() throws IOException {
        // 3️⃣ Check if stream() is used inside the code

        // Path to the file (adjust if needed)
        String filePath = "src/main/java/EmployeeFilterSort.java";

        String fileContent = Files.readString(Paths.get(filePath));

        boolean usesStream = fileContent.contains(".stream()");

        assertTrue(usesStream, "filterAndSort() must use Stream API");
    }
}
