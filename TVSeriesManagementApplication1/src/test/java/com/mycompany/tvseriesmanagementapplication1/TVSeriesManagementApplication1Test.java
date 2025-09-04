/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.tvseriesmanagementapplication1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 *
 * @author lab_services_student
 */

public class TVSeriesManagementApplication1Test {
    
    @Test
    void testMainWithMenuLaunch() {
        // Mock user input to launch menu
        provideInput("1\n6\n");
        
        // Capture output
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));
        
        try {
            // Execute main method
            TVSeriesManagementApplication1.main(new String[]{});
            
            // Verify menu was displayed
            String output = outputStream.toString();
            assertTrue(output.contains("LATEST SERIES - 2025"));
            assertTrue(output.contains("Please select one of the following menu items:"));
        } finally {
            // Restore original System.out
            System.setOut(originalOut);
        }
    }

    @Test
    void testMainWithExit() {
        // Mock user input to exit directly
        provideInput("0\n");
        
        // Capture output
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));
        
        try {
            // Execute main method
            TVSeriesManagementApplication1.main(new String[]{});
            
            // Verify exit message
            String output = outputStream.toString();
            assertTrue(output.contains("Application exited."));
        } finally {
            // Restore original System.out
            System.setOut(originalOut);
        }
    }

    private void provideInput(String data) {
        System.setIn(new ByteArrayInputStream(data.getBytes()));
    }
}