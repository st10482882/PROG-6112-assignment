/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.librarymanagementsystem;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author lab_services_student
 */

public class BookTest {

    @Test
    public void testBookCreation() {
        Book book = new Book("Test Book", "BK001", "John Doe", "1234567890");
        
        assertEquals("Test Book", book.getTitle());
        assertEquals("BK001", book.getItemId());
        assertEquals("John Doe", book.getAuthor());
        assertEquals("1234567890", book.getIsbn());
    }

    @Test
    public void testBookSetters() {
        Book book = new Book("Old Title", "OLD001", "Old Author", "0000000000");
        
        book.setTitle("New Title");
        book.setItemId("NEW001");
        book.setAuthor("New Author");
        book.setIsbn("1111111111");
        
        assertEquals("New Title", book.getTitle());
        assertEquals("NEW001", book.getItemId());
        assertEquals("New Author", book.getAuthor());
        assertEquals("1111111111", book.getIsbn());
    }

    @Test
    public void testBookGetDetails() {
        Book book = new Book("Sample Book", "BK001", "Jane Smith", "9876543210");
        
        String details = book.getDetails();
        assertTrue(details.contains("ID: BK001"));
        assertTrue(details.contains("Title: Sample Book"));
        assertTrue(details.contains("Author: Jane Smith"));
        assertTrue(details.contains("ISBN: 9876543210"));
    }
}