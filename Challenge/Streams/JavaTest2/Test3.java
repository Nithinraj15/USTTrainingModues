import java.util.HashSet;
import java.util.Set;
import java.util.Objects;

class Book {
	private String isbn;
	private String title;
	private String author;

    public Book(String author, String isbn, String title) {
        this.author = author;
        this.isbn = isbn;
        this.title = title;
    }


	public String getIsbn() {
		return isbn;
	}

	public String getTitle() {
		return title;
	}

	public String getAuthor() {
		return author;
	}

	@Override
	public boolean equals(Object o) {
		if(this == o) return true;
        if(this == null || getClass() != this.getClass()) return false;
        Book books = (Book) o;
		return Objects.equals(title,books.title);
	}

	@Override
	public int hashCode() {
		return Objects.hash(title);
	}
}

public class Library {
	private Set<Book> books;

	public Library() {
		this.books = new HashSet<>();
	}

	public boolean addBook(Book book) {
		return books.add(book);
	}

	public boolean removeBook(String isbn) {
		// Your code here
        if(books.contains(isbn))
		    return books.remove(isbn) ;
	}

	public Book findBookByISBN(String isbn) {
		for(Book book1 : books){
            if(book1.getIsbn().equals(isbn)){
                return book1;
            }
        }
		return null;
	}

	public int getTotalBooks() {
		return books.size();
	}
}