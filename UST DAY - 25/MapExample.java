import java.util.HashMap;
import java.util.Map;

public class MapExample {
    public static void main(String[] args) {
        // Creating a HashMap where keys are employee IDs (Integer) and values are employee names (String)
        Map<Integer, String> employeeMap = new HashMap<>();

        // Adding entries to the map
        employeeMap.put(101, "John");
        employeeMap.put(102, "Alice");
        employeeMap.put(103, "Tom");
        employeeMap.put(104, "Ausan");

        // Display the map
        System.out.println("Employee Map: " + employeeMap);
       // for(Map.En)
        for(Map.Entry<Integer,String> entry : employeeMap.entrySet()){
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
        employeeMap.entrySet().stream()
        .filter(s->s.getKey()>101)
        .sorted(Map.Entry.comparingByValue())
        .forEach(s->System.out.println(s.getKey() + " " + s.getValue()));
    }
}
