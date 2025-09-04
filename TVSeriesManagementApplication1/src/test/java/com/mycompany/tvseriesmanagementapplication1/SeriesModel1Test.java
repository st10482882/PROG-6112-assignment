/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.tvseriesmanagementapplication1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author lab_services_student
 */
public class SeriesModel1Test {
    
 @Test
    void testSeriesModelConstructorAndGetters() {
        SeriesModel1 series = new SeriesModel1("101", "Extreme Sports", 12, 10);
        
        assertEquals("101", series.getSeriesId());
        assertEquals("Extreme Sports", series.getSeriesName());
        assertEquals(12, series.getSeriesAge());
        assertEquals(10, series.getSeriesNumberOfEpisodes());
    }

    @Test
    void testSeriesModelSetters() {
        SeriesModel1 series = new SeriesModel1();
        
        series.setSeriesId("102");
        series.setSeriesName("Bargain Hunters");
        series.setSeriesAge(10);
        series.setSeriesNumberOfEpisodes(15);
        
        assertEquals("102", series.getSeriesId());
        assertEquals("Bargain Hunters", series.getSeriesName());
        assertEquals(10, series.getSeriesAge());
        assertEquals(15, series.getSeriesNumberOfEpisodes());
    }

    @Test
    void testToString() {
        SeriesModel1 series = new SeriesModel1("103", "Home Cooking", 10, 20);
        String expected = "Series ID: 103\nSeries Name: Home Cooking\nAge Restriction: 10\nNumber of Episodes: 20";
        
        assertEquals(expected, series.toString());
    }
}