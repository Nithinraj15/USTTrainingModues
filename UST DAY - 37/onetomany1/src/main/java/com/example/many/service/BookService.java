package com.example.many.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.many.model.Book;
import com.example.many.repository.BookRepository;

import jakarta.transaction.Transactional;

@Service
public class BookService {
    
    @Autowired 
    private BookRepository br;
   
    
    public Book createBook(Book book){
        return br.save(book);
    }

    public List<Book> getAllBook(){
        return br.findAll();
    }

    public Book getBookById(Long Id){
        return br.findById(Id).orElse(null);
    }

    @Transactional
    public Book updateBook(Book books){
        Book ExBook = br.findById(books.getId()).orElse(null);
        ExBook.setTitle(books.getTitle());
        ExBook.setIsbn(books.getIsbn());
        if(books.getAuthor()!=null){
        ExBook.setAuthor(books.getAuthor());
        }
        return br.save(ExBook);
    }

    public boolean deleteBook(Long Id){
        if(br.existsById(Id)){
            br.deleteById(Id);
            return true;
        }
        return false;
    }

    public List<Book> getBookByTitleorIsbn(String isbn, String title){
        return br.findByTitleOrIsbn(title, isbn);
    }
    public List<Book> getIdBetweenInBooks(int start, int end){
        return br.findByIdBetween(start, end);
    }
}
