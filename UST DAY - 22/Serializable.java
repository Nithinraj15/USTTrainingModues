import java.io.*;
class Serializable{
    public static void main(String[] args) {
        Book book = new Book("Gokul","12-23456",245.99,"Java Programming");
        try (FileOutputStream buf = new FileOutputStream("Book.ser");
    ObjectOutputStream ob = new ObjectOutputStream(buf)){
            ob.writeObject(buf);
            System.out.println("Book class is serialized at Book.ser");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}