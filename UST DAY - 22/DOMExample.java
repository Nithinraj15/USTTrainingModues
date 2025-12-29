
import java.io.*;
import javax.xml.parsers.*;
import org.w3c.dom.*;

public class DOMExample {
    public static void main(String[] args) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            File InputFile = new File("books.xml");
            Document doc = builder.parse(InputFile);
            doc.getDocumentElement().normalize();
            NodeList booklist = doc.getElementsByTagName("book");
            for(int i=0;i<booklist.getLength();i++){
                Node bookNode = booklist.item(i);
                if(bookNode.getNodeType() == Node.ELEMENT_NODE){
                    Element bookElement = (Element) bookNode;
                    String bookId = bookElement.getAttribute("id");
                    String author = bookElement.getElementsByTagName("author").item(0).getTextContent();
                    String title = bookElement.getElementsByTagName("title").item(0).getTextContent();
                    System.out.println("Book ID: " + bookId);
                     System.out.println("Title: " + title);
                    System.out.println("Author: " + author);
                   
                    System.out.println();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
