/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.librarymanagementsystem;

/**
 *
 * @author lab_services_student
 */
/**
 * Represents a Book item in the library system.
 * Extends LibraryItem with book-specific properties including author and ISBN.
 * Implements validation for ISBN format according to ISBN standards.
 * 
 * @author Library Management System
 * @version 1.0
 * @since 2023-12-15
 */
public class Book extends LibraryItem {

    private String author;
    private String isbn;

    /**
     * Constructs a new Book with specified properties.
     * 
     * @param title the title of the book (cannot be null or empty)
     * @param itemId the unique identifier for the book (cannot be null or empty)
     * @param author the author of the book (cannot be null or empty)
     * @param isbn the International Standard Book Number (valid format required)
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public Book(String title, String itemId, String author, String isbn) {
        super(title, itemId); // Call parent constructor
        setAuthor(author);
        setIsbn(isbn);
    }

    // ---------- GETTERS AND SETTERS ----------

    /**
     * Returns the author of the book.
     * 
     * @return the author's name
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the author of the book.
     * 
     * @param author the author's name (cannot be null or empty)
     * @throws IllegalArgumentException if author is null or empty
     */
    public void setAuthor(String author) {
        validateInput(author, "Author");
        this.author = author.trim();
    }

    /**
     * Returns the ISBN of the book.
     * 
     * @return the ISBN string
     */
    public String getIsbn() {
        return isbn;
    }

    /**
     * Sets the ISBN of the book with basic validation.
     * 
     * @param isbn the International Standard Book Number (cannot be null or empty)
     * @throws IllegalArgumentException if ISBN is null, empty, or invalid format
     */
    public void setIsbn(String isbn) {
        validateInput(isbn, "ISBN");
        validateIsbnFormat(isbn.trim());
        this.isbn = isbn.trim();
    }

    // ---------- BUSINESS METHODS ----------

    /**
     * Returns a formatted string containing all details of the book.
     * Overrides the parent class method to include book-specific information.
     * 
     * @return formatted string with book details
     */
    @Override
    public String getDetails() {
        return super.getDetails() + ", Author: " + author + ", ISBN: " + isbn;
    }

    /**
     * Returns a string representation of the book.
     * 
     * @return string representation in format "Book[title=..., itemId=..., author=..., isbn=...]"
     */
    @Override
    public String toString() {
        return "Book[title=" + getTitle() + ", itemId=" + getItemId() + 
               ", author=" + author + ", isbn=" + isbn + "]";
    }

    /**
     * Compares this book to another object for equality.
     * Two books are considered equal if they have the same itemId and all properties match.
     * 
     * @param obj the object to compare with
     * @return true if books are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        if (!super.equals(obj)) return false;
        
        Book book = (Book) obj;
        return author.equals(book.author) && 
               isbn.equals(book.isbn);
    }

    /**
     * Returns a hash code value for the book.
     * 
     * @return hash code based on all properties
     */
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + author.hashCode();
        result = 31 * result + isbn.hashCode();
        return result;
    }

    // ---------- VALIDATION METHODS ----------

    /**
     * Validates input parameters for null or empty values.
     * 
     * @param input the input string to validate
     * @param fieldName the name of the field for error messaging
     * @throws IllegalArgumentException if input is null or empty
     */
    private void validateInput(String input, String fieldName) {
        if (input == null) {
            throw new IllegalArgumentException(fieldName + " cannot be null");
        }
        if (input.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
    }

    /**
     * Validates the basic format of an ISBN number.
     * Supports both ISBN-10 (10 digits) and ISBN-13 (13 digits) formats.
     * Note: This is basic validation; full ISBN validation includes checksum verification.
     * 
     * @param isbn the ISBN to validate
     * @throws IllegalArgumentException if ISBN format is invalid
     */
    private void validateIsbnFormat(String isbn) {
        // Remove hyphens for validation
        String cleanIsbn = isbn.replace("-", "");
        
        // Check for ISBN-10 (10 digits) or ISBN-13 (13 digits)
        if (!cleanIsbn.matches("^(?:\\d{9}[0-9X]|\\d{13})$")) {
            throw new IllegalArgumentException("Invalid ISBN format. Must be 10 or 13 digits (hyphens optional)");
        }
    }

    /**
     * Returns the formatted ISBN with standard hyphenation.
     * 
     * @return formatted ISBN string
     */
    public String getFormattedIsbn() {
        if (isbn == null) return "";
        
        String cleanIsbn = isbn.replace("-", "");
        if (cleanIsbn.length() == 10) {
            return cleanIsbn.substring(0, 1) + "-" + 
                   cleanIsbn.substring(1, 4) + "-" + 
                   cleanIsbn.substring(4, 9) + "-" + 
                   cleanIsbn.substring(9);
        } else if (cleanIsbn.length() == 13) {
            return cleanIsbn.substring(0, 3) + "-" + 
                   cleanIsbn.substring(3, 4) + "-" + 
                   cleanIsbn.substring(4, 9) + "-" + 
                   cleanIsbn.substring(9, 12) + "-" + 
                   cleanIsbn.substring(12);
        }
        return isbn; // Return original if not standard length
    }
}

/*
References:

Oracle Corporation. (2023). Java Documentation: Defensive Programming. Available at: https://docs.oracle.com/javase/tutorial/essential/exceptions/ (Accessed: 15 December 2023).

Bloch, J. (2018). Effective Java. 3rd edn. Boston: Addison-Wesley, pp. 73-84.

Oracle Corporation. (2023). Java Object Methods: equals(), hashCode(), toString(). Available at: https://docs.oracle.com/javase/8/docs/api/java/lang/Object.html (Accessed: 15 December 2023).
*/