/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.librarymanagementsystem;

/**
 *
 * @author lab_services_student
 */
/**
 * Represents a DVD item in the library system.
 * Extends LibraryItem with DVD-specific properties including director and duration.
 * 
 * @author Library Management System
 * @version 1.0
 * @since 2023-12-15
 */
public class DVD extends LibraryItem {
  
    private String director;
    private int durationMinutes;

    /**
     * Constructs a new DVD with specified properties.
     * 
     * @param title the title of the DVD (cannot be null or empty)
     * @param itemId the unique identifier for the DVD (cannot be null or empty)
     * @param director the director of the DVD (cannot be null or empty)
     * @param durationMinutes the duration in minutes (must be positive)
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public DVD(String title, String itemId, String director, int durationMinutes) {
        super(title, itemId); // Call parent constructor
        setDirector(director);
        setDurationMinutes(durationMinutes);
    }

    // ---------- GETTERS AND SETTERS ----------

    /**
     * Returns the director of the DVD.
     * 
     * @return the director's name
     */
    public String getDirector() {
        return director;
    }

    /**
     * Sets the director of the DVD.
     * 
     * @param director the director's name (cannot be null or empty)
     * @throws IllegalArgumentException if director is null or empty
     */
    public void setDirector(String director) {
        validateInput(director, "Director");
        this.director = director.trim();
    }

    /**
     * Returns the duration of the DVD in minutes.
     * 
     * @return duration in minutes
     */
    public int getDurationMinutes() {
        return durationMinutes;
    }

    /**
     * Sets the duration of the DVD in minutes.
     * 
     * @param durationMinutes the duration in minutes (must be positive)
     * @throws IllegalArgumentException if duration is not positive
     */
    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Duration must be a positive number");
        }
        this.durationMinutes = durationMinutes;
    }

    // ---------- BUSINESS METHODS ----------

    /**
     * Returns a formatted string containing all details of the DVD.
     * Overrides the parent class method to include DVD-specific information.
     * 
     * @return formatted string with DVD details
     */
    @Override
    public String getDetails() {
        return super.getDetails() + ", Director: " + director + ", Duration: " + durationMinutes + " mins";
    }

    /**
     * Returns a string representation of the DVD.
     * 
     * @return string representation in format "DVD[title=..., itemId=..., director=..., duration=...]"
     */
    @Override
    public String toString() {
        return "DVD[title=" + getTitle() + ", itemId=" + getItemId() + 
               ", director=" + director + ", durationMinutes=" + durationMinutes + "]";
    }

    /**
     * Compares this DVD to another object for equality.
     * Two DVDs are considered equal if they have the same itemId and all properties match.
     * 
     * @param obj the object to compare with
     * @return true if DVDs are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        if (!super.equals(obj)) return false;
        
        DVD dvd = (DVD) obj;
        return durationMinutes == dvd.durationMinutes && 
               director.equals(dvd.director);
    }

    /**
     * Returns a hash code value for the DVD.
     * 
     * @return hash code based on all properties
     */
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + director.hashCode();
        result = 31 * result + durationMinutes;
        return result;
    }

    // ---------- VALIDATION METHODS ----------

    /**
     * Validates input parameters for null or empty values.
     * 
     * @param input the input string to validate
     * @param fieldName the name of the field for error messaging
     * @throws IllegalArgumentException if input is null or empty
     */
    private void validateInput(String input, String fieldName) {
        if (input == null) {
            throw new IllegalArgumentException(fieldName + " cannot be null");
        }
        if (input.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
    }
}
/*
References:

Oracle Corporation. (2023). Java Documentation: Defensive Programming. Available at: https://docs.oracle.com/javase/tutorial/essential/exceptions/ (Accessed: 15 December 2023).

Bloch, J. (2018). Effective Java. 3rd edn. Boston: Addison-Wesley, pp. 73-84.

Oracle Corporation. (2023). Java Object Methods: equals(), hashCode(), toString(). Available at: https://docs.oracle.com/javase/8/docs/api/java/lang/Object.html (Accessed: 15 December 2023).
*/