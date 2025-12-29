package com.example.many.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.many.model.Book;
import com.example.many.service.BookService;
@RequestMapping("/api/book")
@RestController
public class BookController {
    @Autowired
    private BookService bs;

    @PostMapping("/book")
    public ResponseEntity<Book> createBooks(@RequestBody Book books){
        Book book = bs.createBook(books);
        return new ResponseEntity<>(book, HttpStatus.CREATED);
    }
    @GetMapping("/getBook")
    public ResponseEntity<List<Book>> getAllBooks(){
        List<Book> books = bs.getAllBook();
        if(books.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(books);
    }
    @GetMapping("/getBook/{Id}")
    public ResponseEntity<Book> getBookByIds(@PathVariable Long Id){
        return ResponseEntity.ok(bs.getBookById(Id));
    }
     @PutMapping("/UpdateBook")
     public ResponseEntity<Book> updateBooks(@RequestBody Book books){
        Book updateBook = bs.updateBook(books);
        if(updateBook!=null){
        return new ResponseEntity<>(updateBook, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(updateBook,HttpStatus.NO_CONTENT);
        }
    }
    @DeleteMapping("/DeleteBook/{Id}")
    public ResponseEntity<HttpStatus> deleteBooks(@PathVariable Long Id){
        bs.deleteBook(Id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @GetMapping("/search")
    public ResponseEntity<List<Book>> getBooksByTitleorIsbn(@RequestParam(required=false) String title, @RequestParam(required=false) String isbn){
        return new ResponseEntity<>(bs.getBookByTitleorIsbn(isbn, title),HttpStatus.ACCEPTED);
    }
    
    @GetMapping("/searchId")
    public ResponseEntity<List<Book>> getIdBetweenBooks(@RequestParam int start, @RequestParam int end){
        return new ResponseEntity<>(bs.getIdBetweenInBooks(start, end), HttpStatus.ACCEPTED);
    } 
}
