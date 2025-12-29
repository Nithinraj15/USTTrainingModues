import java.io.*;
import javax.xml.parsers.*;
import org.xml.sax.*;
import org.xml.sax.helpers.*;

public class SAXParserExample extends DefaultHandler {
    private int bookCount = 0;
    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) {
        if (qName.equalsIgnoreCase("book")) {
            bookCount++; 
        }
        if (qName.equalsIgnoreCase("genre")) {
            String genre = attributes.getValue("genre");
            if (genre != null && genre.equals("Fantasy")) {
                String title = attributes.getValue("title");
                System.out.println("Fantasy Book: " + title);
            }
        }
    }

    @Override
    public void endDocument() {
        System.out.println("Total number of books: " + bookCount);
    }

    public static void main(String[] args) {
        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser parser = factory.newSAXParser();
            SAXParserExample handler = new SAXParserExample();

            File inputFile = new File("books.xml");
            parser.parse(inputFile, handler);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
