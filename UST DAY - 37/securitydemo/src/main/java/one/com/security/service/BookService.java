package one.com.security.service;

import org.springframework.beans.factory.annotation.Autowired;

import one.com.security.model.Book;
import one.com.security.repository.AuthorRepository;
import one.com.security.repository.BookRepository;
import java.util.List;
import java.util.Optional;

public class BookService {
     @Autowired
    private AuthorRepository ar;
    @Autowired
    private BookRepository br;

    public List<Book> getAllAuthors(){
       return br.findAll();
    }
    public Optional<Book> getAuthorById(Long Id){
        return br.findById(Id);
    }

    public Book createAuthor(Book books){
        return br.save(books);
  

      public Book updateAuthor(Book books){
        Book oldBook = br.findById(books.getId()).orElse(null);
        if(oldBook != null){
            oldBook.setId(books.getId());
            oldBook.setTitle(books.getTitle());
            oldBook.setIsbn(books.getIsbn());
            if (books.getAuthor() != null)P {
            oldBook.setAuthor(books.getAuthor());  // Update the author
            }
            return br.save(books);
        }
        return null;
      }
      public void deleteBook(Long Id){
        br.deleteById(Id);
      }
}
