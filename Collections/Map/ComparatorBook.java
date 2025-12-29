
import java.util.Comparator;

public class ComparatorBook implements Comparator<Book>{
    public int compare(Book b1, Book b2){
        return b1.getAuthor().compareTo(b2.getAuthor());
    }
}