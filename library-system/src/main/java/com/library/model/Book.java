package com.library.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "books")
public class Book {

    @Id
    private String id;

    private String title;
    private String author;
    private int stock;

    // ⭐ NEW FIELDS
    private boolean issued;
    private String issueCode;
    private String returnCode;

    public Book() {}

    public Book(String title, String author, int stock) {
        this.title = title;
        this.author = author;
        this.stock = stock;
        this.issued = false;
    }

    // GETTERS & SETTERS

    public String getId() { return id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public boolean isIssued() { return issued; }
    public void setIssued(boolean issued) { this.issued = issued; }

    public String getIssueCode() { return issueCode; }
    public void setIssueCode(String issueCode) { this.issueCode = issueCode; }

    public String getReturnCode() { return returnCode; }
    public void setReturnCode(String returnCode) { this.returnCode = returnCode; }

    // ⭐ ISSUE BOOK LOGIC
    public void issueBook() {
        if (stock <= 0) {
            throw new RuntimeException("Book not available");
        }
        if (issued) {
            throw new RuntimeException("Book already issued");
        }

        this.issued = true;
        this.stock--;

        // generate simple issue code
        this.issueCode = "ISSUE-" + System.currentTimeMillis();
    }

    // ⭐ RETURN BOOK LOGIC
    public void returnBook() {
        if (!issued) {
            throw new RuntimeException("Book is not issued");
        }

        this.issued = false;
        this.stock++;

        // generate return code
        this.returnCode = "RETURN-" + System.currentTimeMillis();
    }

    // ⭐ STATUS
    public String getAvailability() {
        if (stock < 1) return "NOT AVAILABLE";
        if (issued) return "ISSUED";
        return "AVAILABLE";
    }
}