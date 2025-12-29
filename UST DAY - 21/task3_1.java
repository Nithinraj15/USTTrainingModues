
import java.io.Serializable;
class Book implements Serializable{
    private String title;
    private String author;
    private double price;
    private static final long serialVersionUID = 1L;
    
    public Book(String author, double price, String title) {
        this.author = author;
        this.price = price;
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }
    @Override
   public String toString() {
        return "Book[Title: " + title +", Author: " + author + ", Price: " + price + "]";
    }
}
