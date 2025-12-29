
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

class Task5{
    public static void main(String[] args) {
        try (BufferedWriter buf = new BufferedWriter(new FileWriter("input.csv"))){
            buf.write("Name,Age,City\n");
            buf.write("Alice,30,New York\n");
            buf.write("Bob,24,London\n");
            buf.write("Charlie,35,New York\n");
            buf.write("David,28,Paris\n");
            buf.write("Eve,40,London\n");
            System.out.println("File Written Successfully");
        } catch (IOException e) {
            System.err.println("Error occured during File Writing");
            e.printStackTrace();
        }
    }
}