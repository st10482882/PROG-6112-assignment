/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.librarymanagementsystem;

/**
 *
 * @author lab_services_student
 */
public class DVD extends LibraryItem {
  
  private String director;
    private int durationMinutes;

    public DVD(String title, String itemId, String director, int durationMinutes) {
        super(title, itemId); // Call parent constructor
        this.director = director;
        this.durationMinutes = durationMinutes;
    }

    // Getters and Setters
    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    // Override getDetails method
    @Override
    public String getDetails() {
        return super.getDetails() + ", Director: " + director + ", Duration: " + durationMinutes + " mins";
    }  
    
}
