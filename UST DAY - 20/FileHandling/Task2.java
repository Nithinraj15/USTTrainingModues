
import java.io.FileWriter;
import java.io.IOException;

class Task2{
    public static void main(String[] args) throws IOException {
       String filepath = "log.txt";
        FileWriter fwr = new FileWriter(filepath);
       fwr.write("User 'learner123' logged in at 10:30 AM.");
       fwr.write("Data processed: 50 records.");
       fwr.write("Application shutting down.");
       System.out.println("Content on the File is written Successfully " + filepath);
       fwr.flush();
       fwr.close();
    }
}