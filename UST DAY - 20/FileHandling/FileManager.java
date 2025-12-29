
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

class FileManager{
    public static void writeToFile(String filePath, String content){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))){
            writer.write(content);
            System.out.println("Content written to the " + filePath + "Successfully");
        }catch(IOException e){
            System.out.println("Error writing on " + filePath + ":" + e.getMessage());
        }
    }
    public static String readFromFile(String filepath){
        String line;
        StringBuilder str = new StringBuilder();
        try(BufferedReader reader = new BufferedReader(new FileReader(filepath))){
            while((line = reader.readLine())!=null){
                str.append(line).append("\n");
            }
            return str.toString();
        }catch(FileNotFoundException e){
            System.out.println("File not found at " + filepath + ".");
        }
        catch(IOException e){
            System.out.println("Error reading from " + filepath + ": " + e.getMessage());
        }
        return null;
    }
    public static void main(String[] args) {
        String filepath = "out.txt";
        String content = "This text is generated example task";
        writeToFile(filepath, content);
        String readContent = readFromFile(filepath);
        if(readContent!=null){
            System.out.println("the content is readed Successfully " + filepath);
            System.out.println(readContent);
        }
        String nonexistentFile = "nonexistent.txt";
        readFromFile(nonexistentFile);
    }
}