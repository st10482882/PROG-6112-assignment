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

public class DVDTest {

    @Test
    public void testDVDCreation() {
        DVD dvd = new DVD("Test DVD", "DVD001", "Director Name", 120);
        
        assertEquals("Test DVD", dvd.getTitle());
        assertEquals("DVD001", dvd.getItemId());
        assertEquals("Director Name", dvd.getDirector());
        assertEquals(120, dvd.getDurationMinutes());
    }

    @Test
    public void testDVDSetters() {
        DVD dvd = new DVD("Old Title", "OLD001", "Old Director", 90);
        
        dvd.setTitle("New Title");
        dvd.setItemId("NEW001");
        dvd.setDirector("New Director");
        dvd.setDurationMinutes(150);
        
        assertEquals("New Title", dvd.getTitle());
        assertEquals("NEW001", dvd.getItemId());
        assertEquals("New Director", dvd.getDirector());
        assertEquals(150, dvd.getDurationMinutes());
    }

    @Test
    public void testDVDGetDetails() {
        DVD dvd = new DVD("Sample DVD", "DVD001", "Steven Spielberg", 135);
        
        String details = dvd.getDetails();
        assertTrue(details.contains("ID: DVD001"));
        assertTrue(details.contains("Title: Sample DVD"));
        assertTrue(details.contains("Director: Steven Spielberg"));
        assertTrue(details.contains("Duration: 135 mins"));
    }
}