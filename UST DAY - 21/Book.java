
import java.io.Serializable;

public class Book implements Serializable{
    private String title;
    private String author;
    private double price;
    private String isbn;
    public Book(String title, String author,double price,String isbn){
        this.title = title;
        this.author = author;
        this.price = price;
        this.isbn = isbn;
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

    public String getIsbn() {
        return isbn;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Book{");
        sb.append("title=").append(title);
        sb.append(", author=").append(author);
        sb.append(", price=").append(price);
        sb.append(", isbn=").append(isbn);
        sb.append('}');
        return sb.toString();
    }
}
