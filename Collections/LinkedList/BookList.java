
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

public class BookList {
    private LinkedList<Book>books; 
    public BookList(){
        books = new LinkedList<>();
    }
    public void addBook(Book book){
        books.add(book);
    }
    public boolean removeBook(String ISBN){
        Iterator<Book> it = books.iterator();
        while (it.hasNext()) {
            Book elem =  it.next();
            if(elem.getISBN().equals(ISBN)){
                it.remove();
                return true;
            }
        }
        return false;
    }
    public Book SearchBook(String name){
        for(Book b1 : books){
            if(b1.getName().equalsIgnoreCase(name)){
                return b1;
            }
        }
        return null;
    }
    public Book searchAuthor(String Author){
        for(Book b1 : books){
            if(b1.getAuthor().equals(Author)){
                return b1;
            }
        }
        return null;
    }
    public void DisplayBook(){
        Iterator it1 = books.iterator();
        while (it1.hasNext()) {
            System.out.println(it1.next()); 
        }
    }
    public void sortname(){
        Collections.sort(books);
    }
    public void sortAuthor(){
        Collections.sort(books, new ComparatorBook());
    }
    public boolean availableBook(String ISBN){
        for(Book b3: books){
            if(b3.getISBN().equals(ISBN)){
                return true;
            }
        }
        return false;
    }
}

