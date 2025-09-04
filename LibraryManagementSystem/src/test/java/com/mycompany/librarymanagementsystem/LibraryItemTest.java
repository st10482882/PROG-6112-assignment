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

public class LibraryItemTest {

    @Test
    public void testLibraryItemCreation() {
        LibraryItem item = new LibraryItem("Test Title", "ITEM001");
        
        assertEquals("Test Title", item.getTitle());
        assertEquals("ITEM001", item.getItemId());
    }

    @Test
    public void testSetters() {
        LibraryItem item = new LibraryItem("Old Title", "OLD001");
        
        item.setTitle("New Title");
        item.setItemId("NEW001");
        
        assertEquals("New Title", item.getTitle());
        assertEquals("NEW001", item.getItemId());
    }

    @Test
    public void testGetDetails() {
        LibraryItem item = new LibraryItem("Sample Book", "BK001");
        
        String details = item.getDetails();
        assertTrue(details.contains("ID: BK001"));
        assertTrue(details.contains("Title: Sample Book"));
    }
}