package com.example.demo.model;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bookId;
    private String bookName;
    private String authorName;
    private double price;
    private String status;

    public Book() {}

    public Book( String name, String author, double price) {
        this.bookName = name;
        this.authorName = author;
        this.price = price;
        this.status = "Available";
    }

    public int getBookId() { return bookId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public void setPrice(double price) { this.price = price; }

    

    @Override
    public String toString() {
        return "Book [bookId=" + bookId + ", bookName=" + bookName + ", authorName=" + authorName + ", price=" + price
                + ", status=" + status + "]";
    }

    
}