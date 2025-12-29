package com.example.one.dto;


import java.time.LocalDateTime;

public class LoanResponse {
    private Long loanId;
    private Long bookCopyId;
    private String bookCopyIdentifier;
    private String bookTitle;
    private LocalDateTime loanDate;
    private LocalDateTime returnDate;
    private String status;

    public LoanResponse() {
    }

    public LoanResponse(Long loanId, Long bookCopyId, String bookCopyIdentifier, String bookTitle, LocalDateTime loanDate, LocalDateTime returnDate, String status) {
        this.loanId = loanId;
        this.bookCopyId = bookCopyId;
        this.bookCopyIdentifier = bookCopyIdentifier;
        this.bookTitle = bookTitle;
        this.loanDate = loanDate;
        this.returnDate = returnDate;
        this.status = status;
    }

    public Long getLoanId() {
        return loanId;
    }

    public void setLoanId(Long loanId) {
        this.loanId = loanId;
    }

    public Long getBookCopyId() {
        return bookCopyId;
    }

    public void setBookCopyId(Long bookCopyId) {
        this.bookCopyId = bookCopyId;
    }

    public String getBookCopyIdentifier() {
        return bookCopyIdentifier;
    }

    public void setBookCopyIdentifier(String bookCopyIdentifier) {
        this.bookCopyIdentifier = bookCopyIdentifier;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public LocalDateTime getLoanDate() {
        return loanDate;
    }

    public void setLoanDate(LocalDateTime loanDate) {
        this.loanDate = loanDate;
    }

    public LocalDateTime getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
