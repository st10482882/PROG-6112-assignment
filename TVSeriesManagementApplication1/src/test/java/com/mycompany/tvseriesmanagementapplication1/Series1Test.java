/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.tvseriesmanagementapplication1;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
/**
 *
 * @author lab_services_student
 */

public class Series1Test {
    
    private Series1 series;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private final java.io.InputStream originalIn = System.in;
    
    @BeforeEach
    void setUp() {
        series = new Series1();
        System.setOut(new PrintStream(outputStream));
    }
    
    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        System.setIn(originalIn);
    }
    
    private void provideInput(String data) {
        System.setIn(new ByteArrayInputStream(data.getBytes()));
    }
    
    private String getOutput() {
        return outputStream.toString();
    }

    @Test
    void TestSearchSeries() {
        // Add test data
        SeriesModel1 testSeries = new SeriesModel1("101", "Extreme Sports", 12, 10);
        series.getSeriesList().add(testSeries);
        
        // Mock user input
        provideInput("101\n");
        
        // Execute search
        series.SearchSeries();
        
        // Verify output contains expected data
        String output = getOutput();
        assertTrue(output.contains("SERIES ID: 101"));
        assertTrue(output.contains("SERIES NAME: Extreme Sports"));
        assertTrue(output.contains("SERIES AGE RESTRICTION: 12"));
        assertTrue(output.contains("SERIES NUMBER OF EPISODES: 10"));
    }

    @Test
    void TestSearchSeries_SeriesNotFound() {
        // Mock user input for non-existent ID
        provideInput("999\n");
        
        // Execute search
        series.SearchSeries();
        
        // Verify error message
        String output = getOutput();
        assertTrue(output.contains("Series with Series Id: 999 was not found!"));
    }

    @Test
    void TestUpdateSeries() {
        // Add test data
        SeriesModel1 testSeries = new SeriesModel1("101", "Extreme Sports", 12, 10);
        series.getSeriesList().add(testSeries);
        
        // Mock user input for update
        provideInput("101\nExtreme Sports 2025\n10\n12\n");
        
        // Execute update
        series.UpdateSeries();
        
        // Verify the series was updated
        SeriesModel1 updatedSeries = series.getSeriesList().get(0);
        assertEquals("Extreme Sports 2025", updatedSeries.getSeriesName());
        assertEquals(10, updatedSeries.getSeriesAge());
        assertEquals(12, updatedSeries.getSeriesNumberOfEpisodes());
        
        // Verify success message
        String output = getOutput();
        assertTrue(output.contains("Series updated successfully!"));
    }

    @Test
    void TestDeleteSeries() {
        // Add test data
        SeriesModel1 testSeries = new SeriesModel1("101", "Extreme Sports", 12, 10);
        series.getSeriesList().add(testSeries);
        
        // Mock user input for delete with confirmation
        provideInput("101\ny\n");
        
        // Execute delete
        series.DeleteSeries();
        
        // Verify series was deleted
        assertEquals(0, series.getSeriesList().size());
        
        // Verify success message
        String output = getOutput();
        assertTrue(output.contains("Series with Series Id: 101 WAS deleted!"));
    }

    @Test
    void TestDeleteSeries_SeriesNotFound() {
        // Mock user input for non-existent ID
        provideInput("999\n");
        
        // Execute delete
        series.DeleteSeries();
        
        // Verify error message
        String output = getOutput();
        assertTrue(output.contains("Series with ID 999 not found!"));
    }

    @Test
    void TestDeleteSeries_Cancelled() {
        // Add test data
        SeriesModel1 testSeries = new SeriesModel1("101", "Extreme Sports", 12, 10);
        series.getSeriesList().add(testSeries);
        
        // Mock user input for delete with cancellation
        provideInput("101\nn\n");
        
        // Execute delete
        series.DeleteSeries();
        
        // Verify series was NOT deleted
        assertEquals(1, series.getSeriesList().size());
        
        // Verify cancellation message
        String output = getOutput();
        assertTrue(output.contains("Deletion cancelled."));
    }

    @Test
    void TestSeriesAgeRestriction_AgeValid() {
        // Test valid ages through CaptureSeries flow
        provideInput("100\nValid Series\n12\n5\n"); // Valid age 12
        series.CaptureSeries();
        
        // Should capture successfully without age errors
        String output = getOutput();
        assertFalse(output.contains("You have entered an incorrect series age!!!"));
        assertEquals(1, series.getSeriesList().size());
    }

    @Test
    void TestSeriesAgeRestriction_SeriesAgeInValid() {
        // Test invalid age through CaptureSeries flow
        provideInput("101\nInvalid Series\n20\n12\n5\n"); // Invalid age 20, then valid 12
        series.CaptureSeries();
        
        // Should show error message but eventually succeed
        String output = getOutput();
        assertTrue(output.contains("You have entered an incorrect series age!!!"));
        assertEquals(1, series.getSeriesList().size());
    }

    @Test
    void TestSeriesAgeRestriction_NonNumeric() {
        // Test non-numeric input through CaptureSeries flow
        provideInput("102\nTest Series\nabc\n12\n5\n"); // Invalid "abc", then valid 12
        series.CaptureSeries();
        
        // Should show error message but eventually succeed
        String output = getOutput();
        assertTrue(output.contains("You have entered an incorrect series age!!!"));
        assertEquals(1, series.getSeriesList().size());
    }

    @Test
    void TestSeriesReport() {
        // Add test data
        series.getSeriesList().add(new SeriesModel1("101", "Extreme Sports", 12, 10));
        series.getSeriesList().add(new SeriesModel1("102", "Bargain Hunters", 10, 15));
        
        // Execute report
        series.SeriesReport();
        
        // Verify report contains all data
        String output = getOutput();
        assertTrue(output.contains("SERIES REPORT - 2025"));
        assertTrue(output.contains("SERIES ID: 101"));
        assertTrue(output.contains("SERIES ID: 102"));
        assertTrue(output.contains("Extreme Sports"));
        assertTrue(output.contains("Bargain Hunters"));
    }

    @Test
    void TestSeriesReport_Empty() {
        // Execute report with empty list
        series.SeriesReport();
        
        // Verify empty message
        String output = getOutput();
        assertTrue(output.contains("No series available."));
    }

    @Test
    void TestCaptureSeries() {
        // Mock user input for capturing series
        provideInput("101\nExtreme Sports\n12\n10\n");
        
        // Execute capture
        series.CaptureSeries();
        
        // Verify series was added
        assertEquals(1, series.getSeriesList().size());
        SeriesModel1 capturedSeries = series.getSeriesList().get(0);
        
        assertEquals("101", capturedSeries.getSeriesId());
        assertEquals("Extreme Sports", capturedSeries.getSeriesName());
        assertEquals(12, capturedSeries.getSeriesAge());
        assertEquals(10, capturedSeries.getSeriesNumberOfEpisodes());
        
        // Verify success message
        String output = getOutput();
        assertTrue(output.contains("Series captured successfully!!!"));
    }
}