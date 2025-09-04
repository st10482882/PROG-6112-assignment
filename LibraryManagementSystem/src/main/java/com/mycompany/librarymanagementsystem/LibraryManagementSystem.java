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

public class LibraryManagementSystem {

    // Use an ArrayList to store library items (dynamic array)
    private final ArrayList<LibraryItem> libraryItems = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        
        LibraryManagementSystem app = new LibraryManagementSystem();
        app.start();
    }

    public void start() {
        int choice;
        do {
            displayMenu();
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    addNewItemUI();
                    break;
                case 2:
                    searchItemUI();
                    break;
                case 3:
                    updateItemUI();
                    break;
                case 4:
                    deleteItemUI();
                    break;
                case 5:
                    printReportUI();
                    break;
                case 6:
                    System.out.println("Exiting application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 6);
    }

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
    private void addNewItemUI() {
        System.out.println("\nAdd New Item");
        System.out.println("Select item type: (1) Book, (2) DVD");
        int type = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Item ID: ");
        String id = scanner.nextLine();

        switch (type) {
            case 1:
                {
                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine();
                    System.out.print("Enter ISBN: ");
                    String isbn = scanner.nextLine();
                    boolean added = addItem(new Book(title, id, author, isbn)); // Call logic method
                    if(added) {
                        System.out.println("Book added successfully!");
                    } else {
                        System.out.println("Error: An item with ID " + id + " already exists.");
                    }       break;
                }
            case 2:
                {
                    System.out.print("Enter Director: ");
                    String director = scanner.nextLine();
                    System.out.print("Enter Duration (minutes): ");
                    int duration = scanner.nextInt();
                    scanner.nextLine();
                    boolean added = addItem(new DVD(title, id, director, duration)); // Call logic method
                    if(added) {
                        System.out.println("DVD added successfully!");
                    } else {
                        System.out.println("Error: An item with ID " + id + " already exists.");
                    }       break;
                }
            default:
                System.out.println("Invalid type.");
                break;
        }
    }

    private void searchItemUI() {
        System.out.print("\nEnter Item ID to search: ");
        String id = scanner.nextLine();
        LibraryItem foundItem = findItemById(id); // Call logic method
        if (foundItem != null) {
            System.out.println("Item found: " + foundItem.getDetails());
        } else {
            System.out.println("Item with ID " + id + " not found.");
        }
    }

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
        if(updated) {
            System.out.println("Item updated successfully!");
        } else {
            System.out.println("Error updating item.");
        }
    }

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

    private void printReportUI() {
        System.out.println(generateReport());
    }

    // ---------- LOGIC METHODS (return values, no UI) ----------
    boolean addItem(LibraryItem item) {
        // Check for duplicate ID first
        if (findItemById(item.getItemId()) != null) {
            return false; // Item with this ID already exists
        }
        libraryItems.add(item);
        return true;
    }

    LibraryItem findItemById(String id) {
        for (LibraryItem item : libraryItems) {
            if (item.getItemId().equals(id)) {
                return item; // Return the found item
            }
        }
        return null; // Return null if not found
    }

    boolean updateItem(String id, String newTitle, String newAuthor, String newDirector, int newDuration) {
        LibraryItem itemToUpdate = findItemById(id);
        if (itemToUpdate == null) {
            return false; // Item not found
        }

        itemToUpdate.setTitle(newTitle);

        switch (itemToUpdate) {
            case Book book -> book.setAuthor(newAuthor);
            case DVD dvd -> {
                dvd.setDirector(newDirector);
                dvd.setDurationMinutes(newDuration);
            }
            default -> {
            }
        }
        return true;
    }

    boolean deleteItem(String id) {
        LibraryItem itemToDelete = findItemById(id);
        if (itemToDelete != null) {
            libraryItems.remove(itemToDelete);
            return true;
        }
        return false;
    }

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