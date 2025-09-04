/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tvseriesmanagementapplication1;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class Series1 {
  
    private ArrayList<SeriesModel1> seriesList = new ArrayList<>();
 Scanner scanner = new Scanner(System.in);
 
    public void CaptureSeries() {
        // Code to capture a new series
        
        System.out.println("CAPTURE A NEW SERIES");  
          System.out.println("*********************"); 
          
          System.out.println("Enter the series ID: "); 
          String seriesID = scanner.next();
          
          System.out.println("Enter the series name: ");
          String seriesName = scanner.next();
         
          int seriesAge = getValidAge();
          
          System.out.println("Enter the number of episodes for "+" " + seriesName + " :");
          int numEpisodes = scanner.nextInt(); 
        
        SeriesModel1 newSeries = new SeriesModel1( seriesID ,seriesName,seriesAge ,numEpisodes);
        seriesList.add(newSeries);
        
           System.out.println("Series captured successfully!1"
                   + "!!"); 
             
    }

    public void SearchSeries() {
        // Code to search for a series by ID
        
        System.out.print("\nEnter the series id to search: ");
        String searchId = scanner.nextLine();
        
        boolean found = false;
        for (SeriesModel1 series : seriesList) {
            if (series.getSeriesId().equals(searchId)) {
                System.out.println("---");
                System.out.println("SERIES ID: " + series.getSeriesId());
                System.out.println("SERIES NAME: " + series.getSeriesName());
                System.out.println("SERIES AGE RESTRICTION: " + series.getSeriesAge());
                System.out.println("SERIES NUMBER OF EPISODES: " + series.getSeriesNumberOfEpisodes());
                System.out.println("---");
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("---");
            System.out.println("Series with Series Id: " + searchId + " was not found!");
            System.out.println("---");
        } 
        
        
    }

    public void UpdateSeries() {
        // Code to update a series
        
    System.out.print("\nEnter the series id to update: ");
        String updateId = scanner.nextLine();
        
        boolean found = false;
        for (SeriesModel1 series : seriesList) {
            if (series.getSeriesId().equals(updateId)) {
                System.out.print("Enter the series name: ");
                String newName = scanner.nextLine();
                series.setSeriesName(newName);
                
                //Add proper validation for age during update
                int newAge = getValidAge(); // This ensures validation
                series.setSeriesAge(newAge);
                
                System.out.print("Enter the number of episodes: ");
                int newEpisodes = getValidInteger();
                series.setSeriesNumberOfEpisodes(newEpisodes);
                
                System.out.println("Series updated successfully!");
                found = true;
                break;
            }
        }
    
        if (!found) {
            System.out.println("Series with ID " + updateId + " not found!");
        }
    }
    public void DeleteSeries() {
        // Code to delete a series
        
         System.out.print("\nEnter the series id to delete: ");
        String deleteId = scanner.nextLine();
        
        boolean found = false;
        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).getSeriesId().equals(deleteId)) {
                System.out.print("Are you sure you want to delete series " + deleteId + " from the system? Yes (y) to delete: ");
                String confirmation = scanner.nextLine();
                
                if (confirmation.equalsIgnoreCase("y")) {
                    seriesList.remove(i);
                    System.out.println("---");
                    System.out.println("Series with Series Id: " + deleteId + " WAS deleted!");
                    System.out.println("---");
                } else {
                    System.out.println("Deletion cancelled.");
                }
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("Series with ID " + deleteId + " not found!");
        }
    }

    public void SeriesReport() {
        // Code to print all series
        
          System.out.println("\nSERIES REPORT - 2025");
        System.out.println("====================");
        
        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
        } else {
            for (int i = 0; i < seriesList.size(); i++) {
                SeriesModel1 series = seriesList.get(i);
                System.out.println("Series " + (i + 1));
                System.out.println("---");
                System.out.println("SERIES ID: " + series.getSeriesId());
                System.out.println("SERIES NAME: " + series.getSeriesName());
                System.out.println("SERIES AGE RESTRICTION: " + series.getSeriesAge());
                System.out.println("NUMBER OF EPISODES: " + series.getSeriesNumberOfEpisodes());
                System.out.println("---");
            }
        }
    }

    public void ExitSeriesApplication() {
        System.out.println("Thank you for using the TV Series Management Application!");
        System.exit(0);
    }
    
     // Helper method to validate age input
    int getValidAge() {
        int age = 0;
        boolean valid = false;
        
        while (!valid) {
            System.out.print("Enter the series age restriction: ");
            if (scanner.hasNextInt()) {
                age = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                
                if (age >= 2 && age <= 18) {
                    valid = true;
                } else {
                    System.out.println("You have entered an incorrect series age!!!");
                    System.out.println("Age must be between 2 and 18.");
                    System.out.print("Please re-enter the series age >> ");
                }
            } else {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
                scanner.nextLine(); // Clear invalid input
            }
        }
        return age;
    }

    // Helper method to validate integer input
    private int getValidInteger() {
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number!");
            scanner.nextLine(); // Clear invalid input
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        return value;
    }

  /*  // Helper method to return to menu
    private void returnToMenu() {
        System.out.print("\nEnter (1) to launch menu or any other key to exit: ");
        String input = scanner.nextLine();
        if (!input.equals("1")) {
            ExitSeriesApplication();
        }
    }
*/
    // Getter for series list (useful for unit testing)
    public ArrayList<SeriesModel1> getSeriesList() {
        return seriesList;
    }
}
 
/*
Reference List
- Bloch, J. (2008). Effective Java. 2nd ed. Addison-Wesley.
- Eckel, B. (2006). Thinking in Java. 4th ed. Prentice Hall.
- Oracle Corporation. (2022). Java Tutorials. Retrieved from https://docs.oracle.com/javase/tutorial/
- Schildt, H. (2018). Java: A Beginner's Guide. 8th ed. McGraw-Hill Education.
*/
    




