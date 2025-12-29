package com.example.one.dto;

public class CreateBookRequest {
    private String title;
    private String author;
    private String isbn;
    private int numberOfCopies;

    public CreateBookRequest() {
    }

    public CreateBookRequest(String title, String author, String isbn, int numberOfCopies) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.numberOfCopies = numberOfCopies;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getNumberOfCopies() {
        return numberOfCopies;
    }

    public void setNumberOfCopies(int numberOfCopies) {
        this.numberOfCopies = numberOfCopies;
    }
}
