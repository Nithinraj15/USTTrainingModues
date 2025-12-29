package one.com.security.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import one.com.security.model.Author;
import one.com.security.model.Book;
import one.com.security.repository.AuthorRepository;
import one.com.security.repository.BookRepository;

@Service
public class AuthorService {
    @Autowired
    private AuthorRepository ar;
    @Autowired
    private BookRepository br;
    
    public List<Author> getAllAuthors(){
       return ar.findAll();
    }
    public Optional<Author> getAuthorById(Long Id){
        return ar.findById(Id);
    }

    public Author createAuthor(Author author){
        return ar.save(author);
    }

    public Author updateAuthor(Author author){
        Author ath = ar.findById(author.getId()).orElse(null);
        if (ath != null) {
        ath.setId(author.getId());
        ath.setName(author.getName());
         for (Book book : author.getBooks()) {
                book.setAuthor(ath);
                br.save(book);  
            }
            return ar.save(ath);  
        }
        return null;
    }
    public void deleteAuthor(Long Id){
        ar.deleteById(Id);
    }
}