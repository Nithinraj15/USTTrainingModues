package com.example.one.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.one.model.BookCopy;
import com.example.one.model.Loan;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {

    Loan findByBookCopyAndReturnDateIsNull(BookCopy bookCopy);

}
