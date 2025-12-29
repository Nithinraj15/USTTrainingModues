import java.io.*;
import java.util.*;

public class ReadCSVOpenCSV {
    public static void main(String[] args) {
        String filePath = "employees.csv";
        List<String[]> rows = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
             while ((line = reader.readLine()) != null) {
                String[] list = line.split(",");
                rows.add(list);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        for (String[] row : rows) {
            System.out.println(Arrays.toString(row));
            
        }
    }
}
