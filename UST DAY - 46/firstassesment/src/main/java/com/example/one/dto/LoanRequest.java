package com.example.one.dto;


public class LoanRequest {
    private Long bookCopyId;

    public LoanRequest() {
    }

    public LoanRequest(Long bookCopyId) {
        this.bookCopyId = bookCopyId;
    }

    public Long getBookCopyId() {
        return bookCopyId;
    }

    public void setBookCopyId(Long bookCopyId) {
        this.bookCopyId = bookCopyId;
    }
}