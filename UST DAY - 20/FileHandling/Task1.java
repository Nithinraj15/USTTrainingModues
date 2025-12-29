import java.io.*;
class Task1{
    public static void main(String[] args) {
        String path = "myFile.txt";
        try(BufferedReader bfi = new BufferedReader(new FileReader(path));) {
            String line;
            while ((line = bfi.readLine()) != null) {
                System.out.println(line);
            }
        }catch (FileNotFoundException e) {
            System.out.println("The specified file was not found.");
            e.printStackTrace();
        } catch(IOException e){
            System.out.println("An error occurred while reading the file.");
            e.printStackTrace();
        }
    }
}