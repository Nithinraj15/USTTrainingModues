
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
class FileContentReader{
    public static void main(String[] args){
        String line;
        // redaing the file using Buffer reader
        try (BufferedReader reader = new BufferedReader(new FileReader("input.txt"))){
            while((line = reader.readLine()) != null){
                System.out.println(line);
            }          
        } catch (IOException ex) {
            System.out.println("Error occured while reading the file");
                        ex.printStackTrace();
        }
    }
}