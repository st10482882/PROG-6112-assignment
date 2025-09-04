/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tvseriesmanagementapplication1;
import java.util.Scanner;


/**
 *
 * @author lab_services_student
 */
public class TVSeriesManagementApplication1 {

    public static void main(String[] args) {
     
    // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Display application header
        System.out.println("LATEST SERIES - 2025");
        System.out.println("*****************************************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        
        // Capture user input for menu access
        String choice = scanner.nextLine();
        
        // Validate user choice and proceed accordingly
        if (choice.equals("1")) {
            displayMenu(); // Launch main application menu
        } else {
            System.out.println("Application exited."); // Exit application
        }
        
        // Close scanner to prevent resource leak
        scanner.close();
    }
    
    /**
     * Displays the main application menu and handles user navigation
     * Provides access to all CRUD operations for TV series management
     */
    public static void displayMenu() {
        // Initialize Series manager for business logic operations
        Series1 seriesManager = new Series1();
        Scanner scanner = new Scanner(System.in);
        int action; // Variable to store user menu choice
        
        // Main application loop - continues until user chooses to exit
        do {
            // Display menu options to user
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new series.");          // Create operation
            System.out.println("(2) Search for a series.");           // Read operation
            System.out.println("(3) Update series age restriction");  // Update operation
            System.out.println("(4) Delete a series.");               // Delete operation
            System.out.println("(5) Print series report - 2025");     // Report generation
            System.out.println("(6) Exit Application.");              // Application termination
            System.out.print("Enter your choice: ");
            
            // Capture and validate user menu selection
            action = scanner.nextInt();
            scanner.nextLine(); // Consume newline character from input buffer
            
            // Execute functionality based on user selection
            switch(action) {
                case 1: 
                    seriesManager.CaptureSeries(); // Add new TV series
                    break;
                case 2:
                    seriesManager.SearchSeries(); // Search existing series
                    break;
                case 3:
                    seriesManager.UpdateSeries(); // Modify series details
                    break;
                case 4:
                    seriesManager.DeleteSeries(); // Remove series from system
                    break;
                case 5:
                    seriesManager.SeriesReport(); // Generate comprehensive report
                    break;
                case 6:
                    seriesManager.ExitSeriesApplication(); // Terminate application
                    break;
                default: 
                    System.out.println("Invalid action. Please try again."); // Error handling
            }
            
        } while (action != 6); // Continue until exit command (option 6)
        
        // Close scanner resource
        scanner.close();
    }
}

/* REFERENCE LIST

Horstmann, C.S. (2022) Core Java Volume I: Fundamentals. 12th edn. Hoboken, NJ: Pearson Education.

Sierra, K. and Bates, B. (2005) Head First Java. 2nd edn.Sebastopol, CA: O'Reilly Media.

Oracle (2023) Java™ Platform, Standard Edition 17 API Specification. Available at: https://docs.oracle.com/en/java/javase/17/docs/api/ (Accessed: 15 March 2025).

Eckel, B. (2006) Thinking in Java. 4th edn. Upper Saddle River, NJ: Prentice Hall.
*/    
        
        
    

