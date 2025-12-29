public class Book implements Comparable<Book>{
    private String ISBN;
    private String name;
    private String author;

    public Book(String ISBN,String name,String author) {
        this.ISBN = ISBN;
        this.name = name;
        this.author = author;
    }
    public String getISBN(){
        return ISBN;
    }
    public String getName(){
        return name;
    }
    public String getAuthor(){
        return author;
    }
     public void setTitle(String name) {
        this.name = name;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setIsbn(String ISBN) {
        this.ISBN = ISBN;
    }

    // To string method to display book details
    @Override
    public String toString() {
        return "Title: " + name + ", Author: " + author + ", ISBN: " + ISBN;
    }
    public int compareTo(Book other){
        return this.name.compareTo(other.name);
    }
}