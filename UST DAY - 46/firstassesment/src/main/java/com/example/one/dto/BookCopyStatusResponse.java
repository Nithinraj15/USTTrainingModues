package com.example.one.dto;

public class BookCopyStatusResponse {
    private Long bookCopyId;
    private String copyIdentifier;
    private String bookTitle;
    private String currentStatus; 
    private Long activeLoanId; 

    public BookCopyStatusResponse() {
    }

    public BookCopyStatusResponse(Long bookCopyId, String copyIdentifier, String bookTitle, String currentStatus, Long activeLoanId) {
        this.bookCopyId = bookCopyId;
        this.copyIdentifier = copyIdentifier;
        this.bookTitle = bookTitle;
        this.currentStatus = currentStatus;
        this.activeLoanId = activeLoanId;
    }

    public Long getBookCopyId() {
        return bookCopyId;
    }

    public void setBookCopyId(Long bookCopyId) {
        this.bookCopyId = bookCopyId;
    }

    public String getCopyIdentifier() {
        return copyIdentifier;
    }

    public void setCopyIdentifier(String copyIdentifier) {
        this.copyIdentifier = copyIdentifier;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    public Long getActiveLoanId() {
        return activeLoanId;
    }

    public void setActiveLoanId(Long activeLoanId) {
        this.activeLoanId = activeLoanId;
    }
}