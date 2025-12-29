package com.example.many.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.many.model.Author;
import com.example.many.model.Book;
import com.example.many.repository.AuthorRepository;

import jakarta.transaction.Transactional;

@Service
public class AuthorService {
    @Autowired
    private AuthorRepository ar;

    
    public Author createAuthor(Author author){
        if(author.getId()!=null){
            for(Book book : author.getBooks()){
                book.setAuthor(author);
            }
        }else{
            for(Book book : author.getBooks()){
                book.setAuthor(author);
            }
        }
        return ar.save(author);
    }

    public List<Author> getAllAuthor(){
        return ar.findAll();
    }

    public Author getAuthorById(Long Id){
        return ar.findById(Id).orElse(null);
    }

    @Transactional
    public Author updateAuthor(Author author){
        Author ExAuthor = ar.findById(author.getId()).orElse(null);
        if(ExAuthor == null){
            return null;
        }
      //  ExAuthor.setId(author.getId()); // because never be updated
        ExAuthor.setName(author.getName());
        ExAuthor.setEmailId(author.getEmailId());
        if(author.getBooks()!=null){
            for(Book book : author.getBooks()){
                book.setAuthor(author);
            }
        ExAuthor.setBooks(author.getBooks());
        }
        return ar.save(ExAuthor);
    }
    @Transactional
    public boolean deleteAuthorById(Long Id){
        if(ar.existsById(Id)){
            ar.deleteById(Id);
            return true;
        }
        return false;
    }
}
