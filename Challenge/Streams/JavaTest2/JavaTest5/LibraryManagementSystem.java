import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Book {
	private String title;
	private String author;
	private String isbn;
	private double price;

    public Book(String title, String author, String isbn, double price) {
        this.author = author;
        this.isbn = isbn;
        this.price = price;
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public double getPrice() {
        return price;
    }
	
	@Override
	public String toString() {
		return "Title: " + title + ", Author: " + author + ", ISBN: " + isbn + ", Price: $" + String.format("%.2f", price);
	}

    
}

public class LibraryManagementSystem {
	private List<Book> books;
	private Scanner scanner;

	public LibraryManagementSystem() {
		this.books = new ArrayList<>();
		this.scanner = new Scanner(System.in);
	}

	public void addBook() {
        String Title = scanner.nextLine();
        if(Title == ""){
            Title = scanner.nextLine();
        }
        String Author = scanner.nextLine();
        if(Author == ""){
            Author = scanner.nextLine();
        }
        String isbn = scanner.nextLine();
        if(isbn == ""){
            isbn = scanner.nextLine();
        }
        Double price = scanner.nextDouble();
        books.add(new Book(Title,Author,isbn,price));

	}

	public void displayAllBooks() {
        for(Book boo : books){
            System.out.println(boo);
        }
		// Your code here to iterate and print all books
	}

	public void searchBookByIsbn() {
        String SearchBook = scanner.nextLine();
       if(books.contains(SearchBook)){
            System.out.println(books);
       }
	}

	public static void main(String[] args) {
		LibraryManagementSystem lms = new LibraryManagementSystem();
		lms.addBook();
		lms.displayAllBooks();
		lms.searchBookByIsbn();
		lms.scanner.close();
	}
}