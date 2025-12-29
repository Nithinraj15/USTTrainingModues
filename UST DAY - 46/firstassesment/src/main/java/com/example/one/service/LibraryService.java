package com.example.one.service;


import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.one.dto.BookCopyStatusResponse;
import com.example.one.dto.CreateBookRequest;
import com.example.one.dto.LoanResponse;
import com.example.one.exception.LoanOperationException;
import com.example.one.exception.ResourceNotFoundException;
import com.example.one.model.Book;
import com.example.one.model.BookCopy;
import com.example.one.model.Loan;
import com.example.one.repository.BookCopyRepository;
import com.example.one.repository.BookRepository;
import com.example.one.repository.LoanRepository;

@Service
public class LibraryService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private BookCopyRepository bookCopyRepository;

    @Autowired
    private LoanRepository loanRepository;

    @Transactional
    public Book createBook(CreateBookRequest request) {
        Book book = new Book(request.getTitle(), request.getAuthor(), request.getIsbn());
        for (int i = 0; i < request.getNumberOfCopies(); i++) {
            BookCopy copy = new BookCopy(request.getIsbn() + "-" + UUID.randomUUID().toString().substring(0, 8), book);
            book.addCopy(copy);
        }
        return bookRepository.save(book);
    }

    @Transactional
    public LoanResponse loanBookCopy(Long bookCopyId){
        BookCopy bookCopy = bookCopyRepository.findByIdWithPessimisticWriteLock(bookCopyId)
                .orElseThrow(() -> new ResourceNotFoundException("Book copy not found with id: " + bookCopyId));
        Loan existingLoan = loanRepository.findByBookCopyAndReturnDateIsNull(bookCopy);
        if(existingLoan != null){
            throw new LoanOperationException("Book copy is already on loan");
        }
        Loan loan = new Loan();
        loan.setBookCopy(bookCopy);
        loan.setLoanDate(LocalDateTime.now());
        loan.setReturnDate(null);
        loanRepository.save(loan);

        LoanResponse lr = new LoanResponse();
        lr.setBookCopyId(bookCopy.getId());
        lr.setLoanDate(loan.getLoanDate());
        lr.setReturnDate(loan.getReturnDate());
        lr.setStatus("Loan successfully processed.");
        return lr; 
    }

    @Transactional
    public LoanResponse returnLoan(Long loanId) {
        Loan loan = loanRepository.findById(loanId).orElseThrow(()-> new ResourceNotFoundException("Loan not found with id: " + loanId));
        if(loan.getReturnDate()!=null){
            LoanResponse loanResponse = new LoanResponse();
            loanResponse.setLoanId(loan.getId());
            loanResponse.setLoanDate(loan.getLoanDate());
            loanResponse.setReturnDate(loan.getReturnDate());
            loanResponse.setStatus("Loan has already been returned.");
            return loanResponse;
        }
        loan.setReturnDate(LocalDateTime.now());
        loanRepository.save(loan);

        LoanResponse lr = new LoanResponse();
        lr.setLoanId(loan.getId());
        lr.setLoanDate(loan.getLoanDate());
        lr.setReturnDate(loan.getReturnDate());
        lr.setStatus("Loan successfully returned.");
        return lr;
    }

    @Transactional(readOnly = true)
    public BookCopyStatusResponse getCopyStatus(Long bookCopyId) {
        BookCopy bc = bookCopyRepository.findById(bookCopyId).orElseThrow(()->new ResourceNotFoundException("Id not found" + bookCopyId));
        Loan activeLoan = loanRepository.findByBookCopyAndReturnDateIsNull(bc);
        String currentStaus = (activeLoan == null) ? "AVAILABLE":"LOANED";
        Long activeLoanId = (activeLoan == null) ? null : activeLoan.getId();
        BookCopyStatusResponse bookCopyStatusResponse = new BookCopyStatusResponse();
        bookCopyStatusResponse.setBookCopyId(bookCopyId);
        bookCopyStatusResponse.setActiveLoanId(activeLoanId);
        bookCopyStatusResponse.setCurrentStatus(currentStaus);
        
        return bookCopyStatusResponse; 
    }
}
