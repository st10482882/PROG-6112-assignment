/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.librarymanagementsystem;

/**
 *
 * @author lab_services_student
 */
public class Book extends LibraryItem {

private String author;
    private String isbn;

    public Book(String title, String itemId, String author, String isbn) {
        super(title, itemId); // Call parent constructor
        this.author = author;
        this.isbn = isbn;
    }

    // Getters and Setters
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

    // Override getDetails method
    @Override
    public String getDetails() {
        return super.getDetails() + ", Author: " + author + ", ISBN: " + isbn;
    }    
}
