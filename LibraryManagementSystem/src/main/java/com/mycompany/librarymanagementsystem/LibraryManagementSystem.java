/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.librarymanagementsystem;
import java.util.Scanner;
import java.util.ArrayList;
/**
 *
 * @author lab_services_student
 */

/**
 * Library Management System - Main application class
 * Provides a console-based interface for managing library items (Books and DVDs)
 * Implements CRUD operations (Create, Read, Update, Delete) for library items
 */
public class LibraryManagementSystem {

    // Use an ArrayList to store library items (dynamic array)
    private final ArrayList<LibraryItem> libraryItems = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Main method - Entry point of the application
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create and start the application instance
        LibraryManagementSystem app = new LibraryManagementSystem();
        app.start();
    }

    /**
     * Main application loop - displays menu and handles user input
     */
    public void start() {
        int choice;
        do {
            displayMenu();
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            // Process user choice using switch expression
            switch (choice) {
                case 1 -> addNewItemUI();          // Add new item
                case 2 -> searchItemUI();          // Search for item
                case 3 -> updateItemUI();          // Update existing item
                case 4 -> deleteItemUI();          // Delete item
                case 5 -> printReportUI();         // Generate report
                case 6 -> System.out.println("Exiting application. Goodbye!"); // Exit
                default -> System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 6); // Continue until user chooses to exit
    }

    /**
     * Displays the main menu options to the user
     */
    private void displayMenu() {
        System.out.println("\n--- Library Management System ---");
        System.out.println("1. Add New Item");
        System.out.println("2. Search for Item");
        System.out.println("3. Update Item");
        System.out.println("4. Delete Item");
        System.out.println("5. Print Library Report");
        System.out.println("6. Exit");
    }

    // ---------- UI METHODS (handle input/output) ----------

    /**
     * Handles user interface for adding a new library item
     * Supports both Book and DVD types
     */
    private void addNewItemUI() {
        System.out.println("\nAdd New Item");
        System.out.println("Select item type: (1) Book, (2) DVD");
        int type = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Item ID: ");
        String id = scanner.nextLine();

        // Handle different item types using switch expression
        switch (type) {
            case 1 -> { // Book creation
                System.out.print("Enter Author: ");
                String author = scanner.nextLine();
                System.out.print("Enter ISBN: ");
                String isbn = scanner.nextLine();
                boolean added = addItem(new Book(title, id, author, isbn));
                if (added) {
                    System.out.println("Book added successfully!");
                } else {
                    System.out.println("Error: An item with ID " + id + " already exists.");
                }
            }
            case 2 -> { // DVD creation
                System.out.print("Enter Director: ");
                String director = scanner.nextLine();
                System.out.print("Enter Duration (minutes): ");
                int duration = scanner.nextInt();
                scanner.nextLine();
                boolean added = addItem(new DVD(title, id, director, duration));
                if (added) {
                    System.out.println("DVD added successfully!");
                } else {
                    System.out.println("Error: An item with ID " + id + " already exists.");
                }
            }
            default -> System.out.println("Invalid type.");
        }
    }

    /**
     * Handles user interface for searching items by ID
     */
    private void searchItemUI() {
        System.out.print("\nEnter Item ID to search: ");
        String id = scanner.nextLine();
        LibraryItem foundItem = findItemById(id);
        if (foundItem != null) {
            System.out.println("Item found: " + foundItem.getDetails());
        } else {
            System.out.println("Item with ID " + id + " not found.");
        }
    }

    /**
     * Handles user interface for updating existing items
     */
    private void updateItemUI() {
        System.out.print("\nEnter Item ID to update: ");
        String id = scanner.nextLine();
        LibraryItem itemToUpdate = findItemById(id);
        
        if (itemToUpdate == null) {
            System.out.println("Item with ID " + id + " not found.");
            return;
        }
        
        System.out.println("Current details: " + itemToUpdate.getDetails());
        System.out.print("Enter new Title: ");
        String newTitle = scanner.nextLine();

        String newAuthor = "";
        String newDirector = "";
        int newDuration = 0;

        // Handle different item types for specific fields
        if (itemToUpdate instanceof Book) {
            System.out.print("Enter new Author: ");
            newAuthor = scanner.nextLine();
        } else if (itemToUpdate instanceof DVD) {
            System.out.print("Enter new Director: ");
            newDirector = scanner.nextLine();
            System.out.print("Enter new Duration: ");
            newDuration = scanner.nextInt();
            scanner.nextLine();
        }
        
        boolean updated = updateItem(id, newTitle, newAuthor, newDirector, newDuration);
        if (updated) {
            System.out.println("Item updated successfully!");
        } else {
            System.out.println("Error updating item.");
        }
    }

    /**
     * Handles user interface for deleting items with confirmation
     */
    private void deleteItemUI() {
        System.out.print("\nEnter Item ID to delete: ");
        String id = scanner.nextLine();
        System.out.print("Are you sure you want to delete this item? (yes/no): ");
        String confirmation = scanner.nextLine();
        
        if (confirmation.equalsIgnoreCase("yes")) {
            boolean deleted = deleteItem(id);
            if (deleted) {
                System.out.println("Item deleted successfully!");
            } else {
                System.out.println("Item with ID " + id + " not found.");
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    /**
     * Displays the library report to the user
     */
    private void printReportUI() {
        System.out.println(generateReport());
    }

    // ---------- LOGIC METHODS (return values, no UI) ----------

    /**
     * Adds a new item to the library after checking for duplicates
     * @param item The LibraryItem to add
     * @return true if added successfully, false if duplicate ID exists
     */
    boolean addItem(LibraryItem item) {
        // Check for duplicate ID first
        if (findItemById(item.getItemId()) != null) {
            return false; // Item with this ID already exists
        }
        libraryItems.add(item);
        return true;
    }

    /**
     * Finds an item by its ID using linear search
     * @param id The item ID to search for
     * @return The found LibraryItem or null if not found
     */
    LibraryItem findItemById(String id) {
        for (LibraryItem item : libraryItems) {
            if (item.getItemId().equals(id)) {
                return item; // Return the found item
            }
        }
        return null; // Return null if not found
    }

    /**
     * Updates an existing item's properties
     * @param id The ID of the item to update
     * @param newTitle New title value
     * @param newAuthor New author value (for Books)
     * @param newDirector New director value (for DVDs)
     * @param newDuration New duration value (for DVDs)
     * @return true if updated successfully, false if item not found
     */
    boolean updateItem(String id, String newTitle, String newAuthor, String newDirector, int newDuration) {
        LibraryItem itemToUpdate = findItemById(id);
        if (itemToUpdate == null) {
            return false; // Item not found
        }

        itemToUpdate.setTitle(newTitle);

        // Use pattern matching for instanceof (Java 16+ feature)
        switch (itemToUpdate) {
            case Book book -> book.setAuthor(newAuthor);
            case DVD dvd -> {
                dvd.setDirector(newDirector);
                dvd.setDurationMinutes(newDuration);
            }
            default -> {
                // No action for other types (future extensibility)
            }
        }
        return true;
    }

    /**
     * Deletes an item from the library
     * @param id The ID of the item to delete
     * @return true if deleted successfully, false if item not found
     */
    boolean deleteItem(String id) {
        LibraryItem itemToDelete = findItemById(id);
        if (itemToDelete != null) {
            libraryItems.remove(itemToDelete);
            return true;
        }
        return false;
    }

    /**
     * Generates a comprehensive report of all library items
     * @return Formatted string containing all items and their details
     */
    String generateReport() {
        if (libraryItems.isEmpty()) {
            return "No items in the library.";
        }
        StringBuilder report = new StringBuilder("--- Library Report ---\n");
        for (int i = 0; i < libraryItems.size(); i++) {
            report.append("Item ").append(i + 1).append(": ").append(libraryItems.get(i).getDetails()).append("\n");
        }
        return report.toString();
    }
}

/*Reference List

Oracle Corporation. (2023). Java Platform Standard Edition 21 Documentation. Available at: https://docs.oracle.com/en/java/javase/21/docs/api/ (Accessed: 15 December 2023).

Oracle Corporation. (2023). Class ArrayList<E>. Java Platform Standard Edition 21 Documentation. Available at: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayList.html (Accessed: 15 December 2023).

Oracle Corporation. (2023). Class Scanner. Java Platform Standard Edition 21 Documentation. Available at: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Scanner.html (Accessed: 15 December 2023).

Oracle Corporation. (2023). Class StringBuilder. Java Platform Standard Edition 21 Documentation. Available at: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/StringBuilder.html (Accessed: 15 December 2023).

Eck, D.J. (2019). Introduction to Programming Using Java. Version 8.1. Available at: http://math.hws.edu/javanotes/ (Accessed: 15 December 2023).

Bloch, J. (2018). Effective Java. 3rd edn. Boston: Addison-Wesley.

JUnit Team. (2023). JUnit 5 User Guide. Available at: https://junit.org/junit5/docs/current/user-guide/ (Accessed: 15 December 2023).

*/