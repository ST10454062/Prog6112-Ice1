package com.mycompany.citylibrary;
import java.util.Scanner;

public class CityLibrary {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Get number of borrowers with validation
        int numBorrowers = 0;
        while (true) {
            System.out.print("How many people are borrowing books: ");
            String input = scanner.nextLine().trim();
            try {
                numBorrowers = Integer.parseInt(input);
                if (numBorrowers > 0) {
                    break;
                } else {
                    System.out.println("Please enter a positive number.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }

        Borrower[] borrowers = new Borrower[numBorrowers];
        
        // Collect borrower information
        for (int i = 0; i < numBorrowers; i++) {
            System.out.println("\nEnter details for person " + (i + 1));
            
            // First name
            System.out.print("Enter first name: ");
            String firstName = scanner.nextLine().trim();
            while (firstName.isEmpty()) {
                System.out.print("First name cannot be empty. Enter first name: ");
                firstName = scanner.nextLine().trim();
            }

            // Last name
            System.out.print("Enter last name: ");
            String lastName = scanner.nextLine().trim();
            while (lastName.isEmpty()) {
                System.out.print("Last name cannot be empty. Enter last name: ");
                lastName = scanner.nextLine().trim();
            }
            
            // Number of books borrowed
            int books = 0;
            while (true) {
                System.out.print("Enter the number of books borrowed: ");
                String booksBorrowed = scanner.nextLine().trim();
                try {
                    books = Integer.parseInt(booksBorrowed);
                    if (books >= 0) break;
                    System.out.println("Number of books cannot be negative.");
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a valid number.");
                }
            }
            
            // Rate per book
            double rate = 0.0;
            while (true) {
                System.out.print("Enter rate per book: ");
                String rateInput = scanner.nextLine().trim();
                try {
                    rate = Double.parseDouble(rateInput);
                    if (rate >= 0) break;
                    System.out.println("Rate cannot be negative.");
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a valid number.");
                }
            }
            
            // Check if book was returned late
            int overdueDays = 0;
            while (true) {
                System.out.print("Did you return the book late? (yes/no): ");
                String lateInput = scanner.nextLine().trim().toLowerCase();
                if (lateInput.equals("yes")) {
                    while (true) {
                        System.out.print("How many days was it late? ");
                        String daysInput = scanner.nextLine().trim();
                        try {
                            overdueDays = Integer.parseInt(daysInput);
                            if (overdueDays > 0) break;
                            System.out.println("Days late must be positive.");
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input. Please enter a valid number.");
                        }
                    }
                    break;
                } else if (lateInput.equals("no")) {
                    overdueDays = 0;
                    break;
                } else {
                    System.out.println("Please enter 'yes' or 'no'.");
                }
            }

            // Create borrower instance
            borrowers[i] = new Borrower(firstName, lastName, books, rate);
            if (overdueDays > 5) { // Set fine only for overdue days > 5
                borrowers[i].setFine(100.00);
            }
            borrowers[i].calculatePayment(overdueDays);
        }
        
        // Sort borrowers by total payment
        sortBorrowersByPayment(borrowers);
        
        // Display sorted borrowers
        displayBorrowers(borrowers);
        
        scanner.close();
    }
    
    // Bubble sort implementation
    public static void sortBorrowersByPayment(Borrower[] borrowers) {
        int n = borrowers.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (borrowers[j].getTotal() > borrowers[j + 1].getTotal()) {
                    // Swap elements
                    Borrower temp = borrowers[j];
                    borrowers[j] = borrowers[j + 1];
                    borrowers[j + 1] = temp;
                }
            }
        }
    }
    
    // Display sorted borrowers
    public static void displayBorrowers(Borrower[] borrowers) {
        System.out.println("\nSorted Borrowers by Total Payment:");
        System.out.println("----------------------------------------");
        for (Borrower borrower : borrowers) {
            System.out.printf("Name: %s %s, Books: %d, Rate: R%.2f, Fine: R%.2f, Total: R%.2f%n",
                borrower.getFirstName(), borrower.getLastName(),
                borrower.getBooksBorrowed(), borrower.getRatePerBook(),
                borrower.getFine(), borrower.getTotal());
        }
    }
}