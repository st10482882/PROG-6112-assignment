/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.librarymanagementsystem;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author lab_services_student
 */
public class LibraryManagementSystemTest {

    private LibraryManagementSystem lms;

    @BeforeEach
    public void setUp() {
        lms = new LibraryManagementSystem();
    }

    @Test
    public void testAddItemSuccess() {
        Book book = new Book("Test Book", "BK001", "Author", "1234567890");
        boolean result = lms.addItem(book);
        
        assertTrue(result);
    }

    @Test
    public void testAddItemDuplicateId() {
        Book book1 = new Book("Book 1", "BK001", "Author 1", "1111111111");
        Book book2 = new Book("Book 2", "BK001", "Author 2", "2222222222");
        
        boolean firstAdd = lms.addItem(book1);
        boolean secondAdd = lms.addItem(book2);
        
        assertTrue(firstAdd);
        assertFalse(secondAdd);
    }

    @Test
    public void testFindItemByIdExists() {
        Book book = new Book("Test Book", "BK001", "Author", "1234567890");
        lms.addItem(book);
        
        LibraryItem found = lms.findItemById("BK001");
        
        assertNotNull(found);
        assertEquals("BK001", found.getItemId());
    }

    @Test
    public void testFindItemByIdNotExists() {
        LibraryItem found = lms.findItemById("NONEXISTENT");
        
        assertNull(found);
    }

    @Test
    public void testUpdateItemSuccess() {
        Book book = new Book("Old Title", "BK001", "Old Author", "1234567890");
        lms.addItem(book);
        
        boolean result = lms.updateItem("BK001", "New Title", "New Author", "", 0);
        
        assertTrue(result);
        
        Book updatedBook = (Book) lms.findItemById("BK001");
        assertEquals("New Title", updatedBook.getTitle());
        assertEquals("New Author", updatedBook.getAuthor());
    }

    @Test
    public void testUpdateDVD() {
     DVD dvd = new DVD("Old DVD", "DVD001", "Old Director", 90);
    lms.addItem(dvd);
    
    boolean result = lms.updateItem("DVD001", "New DVD", "", "New Director", 120);
    
    assertTrue(result);
    
    LibraryItem foundItem = lms.findItemById("DVD001");
    assertTrue(foundItem instanceof DVD);
    
    DVD updatedDVD = (DVD) foundItem;
    assertEquals("New DVD", updatedDVD.getTitle());
    assertEquals("New Director", updatedDVD.getDirector());
    assertEquals(120, updatedDVD.getDurationMinutes());
}    

    @Test
    public void testUpdateItemNotFound() {
        boolean result = lms.updateItem("NONEXISTENT", "New Title", "New Author", "", 0);
        
        assertFalse(result);
    }

    @Test
    public void testDeleteItemSuccess() {
        Book book = new Book("Test Book", "BK001", "Author", "1234567890");
        lms.addItem(book);
        
        boolean result = lms.deleteItem("BK001");
        
        assertTrue(result);
        assertNull(lms.findItemById("BK001"));
    }

    @Test
    public void testDeleteItemNotFound() {
        boolean result = lms.deleteItem("NONEXISTENT");
        
        assertFalse(result);
    }

    @Test
    public void testGenerateReportEmpty() {
        String report = lms.generateReport();
        
        assertEquals("No items in the library.", report);
    }

    @Test
    public void testGenerateReportWithItems() {
        Book book = new Book("Book Title", "BK001", "Author", "1234567890");
        DVD dvd = new DVD("DVD Title", "DVD001", "Director", 120);
        
        lms.addItem(book);
        lms.addItem(dvd);
        
        String report = lms.generateReport();
        
        assertTrue(report.contains("--- Library Report ---"));
        assertTrue(report.contains("Book Title"));
        assertTrue(report.contains("DVD Title"));
        assertTrue(report.contains("Item 1:"));
        assertTrue(report.contains("Item 2:"));
    }

    @Test
    public void testMixedItemTypes() {
        Book book = new Book("Sample Book", "BK001", "Author", "1234567890");
        DVD dvd = new DVD("Sample DVD", "DVD001", "Director", 120);
        
        lms.addItem(book);
        lms.addItem(dvd);
        
        LibraryItem foundBook = lms.findItemById("BK001");
        LibraryItem foundDVD = lms.findItemById("DVD001");
        
        assertTrue(foundBook instanceof Book);
        assertTrue(foundDVD instanceof DVD);
        assertEquals("Sample Book", foundBook.getTitle());
        assertEquals("Sample DVD", foundDVD.getTitle());
    }
}