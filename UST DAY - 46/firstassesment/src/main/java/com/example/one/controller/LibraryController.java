package com.example.one.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.one.dto.BookCopyStatusResponse;
import com.example.one.dto.CreateBookRequest;
import com.example.one.dto.LoanRequest;
import com.example.one.dto.LoanResponse;
import com.example.one.model.Book;
import com.example.one.service.LibraryService;

@RestController
@RequestMapping("/api/library")
public class LibraryController {

    @Autowired
    private LibraryService libraryService;

    @PostMapping("/books")
    public ResponseEntity<Book> createBook(@RequestBody CreateBookRequest request) {
        Book newBook = libraryService.createBook(request);
        return new ResponseEntity<>(newBook, HttpStatus.CREATED);
    }

    @PostMapping("/loans")
    public ResponseEntity<LoanResponse> loanBookCopy(@RequestBody LoanRequest request) {
        LoanResponse response = libraryService.loanBookCopy(request.getBookCopyId());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/loans/{loanId}/return")
    public ResponseEntity<LoanResponse> returnLoan(@PathVariable Long loanId) {
        LoanResponse response = libraryService.returnLoan(loanId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/copies/{copyId}/status")
    public ResponseEntity<BookCopyStatusResponse> getCopyStatus(@PathVariable Long copyId) {
        BookCopyStatusResponse response = libraryService.getCopyStatus(copyId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
