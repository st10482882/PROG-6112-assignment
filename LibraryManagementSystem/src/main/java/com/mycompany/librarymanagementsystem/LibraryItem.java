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
 * Abstract base class representing a library item.
 * Implements core functionality for all library items with encapsulation.
 * 
 */
public class LibraryItem {
   
    // Private fields for information hiding and encapsulation
    private String title;
    private String itemId;

    /**
     * Constructs a new LibraryItem with specified title and ID.
     * 
     * @param title the title of the library item (cannot be null or empty)
     * @param itemId the unique identifier for the library item (cannot be null or empty)
     * @throws IllegalArgumentException if title or itemId is null or empty
     */
    public LibraryItem(String title, String itemId) {
        validateInput(title, "Title");
        validateInput(itemId, "Item ID");
        
        this.title = title.trim();
        this.itemId = itemId.trim();
    }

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

    // ---------- GETTERS AND SETTERS (ENCAPSULATION) ----------

    /**
     * Returns the title of the library item.
     * 
     * @return the title string
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the library item.
     * 
     * @param title the new title (cannot be null or empty)
     * @throws IllegalArgumentException if title is null or empty
     */
    public void setTitle(String title) {
        validateInput(title, "Title");
        this.title = title.trim();
    }

    /**
     * Returns the unique identifier of the library item.
     * 
     * @return the item ID string
     */
    public String getItemId() {
        return itemId;
    }

    /**
     * Sets the unique identifier of the library item.
     * 
     * @param itemId the new item ID (cannot be null or empty)
     * @throws IllegalArgumentException if itemId is null or empty
     */
    public void setItemId(String itemId) {
        validateInput(itemId, "Item ID");
        this.itemId = itemId.trim();
    }

    // ---------- BUSINESS METHODS ----------

    /**
     * Returns a formatted string containing details of the library item.
     * This method is designed to be overridden by subclasses.
     * 
     * @return formatted string with item details
     */
    public String getDetails() {
        return "ID: " + itemId + ", Title: " + title;
    }

    /**
     * Returns a string representation of the library item.
     * 
     * @return string representation in format "LibraryItem[title=..., itemId=...]"
     */
    @Override
    public String toString() {
        return "LibraryItem[title=" + title + ", itemId=" + itemId + "]";
    }

    /**
     * Compares this library item to another object for equality.
     * Two items are considered equal if they have the same itemId.
     * 
     * @param obj the object to compare with
     * @return true if items are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        LibraryItem that = (LibraryItem) obj;
        return itemId.equals(that.itemId);
    }

    /**
     * Returns a hash code value for the library item.
     * 
     * @return hash code based on itemId
     */
    @Override
    public int hashCode() {
        return itemId.hashCode();
    }
}

/*
References:

Oracle Corporation. (2023). Java Documentation: Defensive Programming. Available at: https://docs.oracle.com/javase/tutorial/essential/exceptions/ (Accessed: 15 December 2023).

Bloch, J. (2018). Effective Java. 3rd edn. Boston: Addison-Wesley, pp. 73-84.

Oracle Corporation. (2023). Java Object Methods: equals(), hashCode(), toString(). Available at: https://docs.oracle.com/javase/8/docs/api/java/lang/Object.html (Accessed: 15 December 2023).
*/