import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class SerializableDemo {
    public static void main(String[] args) {
        Book book = new Book("Java", "Gokul", 456.43, "JAVA123");
        System.out.println(book);
        try (FileOutputStream fout = new FileOutputStream("Book.txt");
             ObjectOutputStream out = new ObjectOutputStream(fout)){
            out.writeObject(book);
            System.out.println("Book object has been serialized to Book.txt");
            
        } catch (IOException e) {
            e.printStackTrace();
        }
        try (FileInputStream fin = new FileInputStream("Book.txt");
            ObjectInputStream oin = new ObjectInputStream(fin)){
            Book deserialized = (Book) oin.readObject();
            System.out.println("The Object Book is Deserialized Successfully");
            System.out.println("Deserialized Book is: " + deserialized);          
                if((book.getTitle().equals(deserialized.getTitle())) && (book.getAuthor().equals(deserialized.getAuthor())) && (book.getIsbn().equals(deserialized.getIsbn()))
                && (book.getPrice() == deserialized.getPrice())){
            System.out.println("Verfication of Deserialization is done Successfully");
        }else{
            System.out.println("Verificatio Failed");
        }
        } catch (Exception e) {
            e.printStackTrace();
        }  
    }
}
