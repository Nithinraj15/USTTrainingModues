import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

class Task4{
    public static void main(String[] args){
        try {
            BufferedWriter bufwr = new BufferedWriter(new FileWriter("log.txt"));
            for (int i = 1; i <= 1000; i++) {
                bufwr.write("This is line number " + i + ".");
                bufwr.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error Occured during writing the file");
            e.printStackTrace();
        }
    }
} 
