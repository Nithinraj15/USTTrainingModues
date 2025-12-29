import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

public class WriteCSVExample {
    public static void main(String[] args) throws IOException {


        try (BufferedInputStream writer = new BufferedInputStream(new FileReader("employees.csv"))) {
                String line;
                while(line == writer.readL)
        }
    }
}
