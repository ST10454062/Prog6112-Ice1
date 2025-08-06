package com.mycompany.citylibrary;

public class Borrower {
    private String firstName;
    private String lastName;
    private int booksBorrowed;
    private double ratePerBook;
    private double fine;
    private double total;
    
    // Default constructor
    public Borrower() {
        this.firstName = "";
        this.lastName = "";
        this.booksBorrowed = 0;
        this.ratePerBook = 0.0;
        this.fine = 0.0;
        this.total = 0.0;
    }
    
    // Overloaded constructor
    public Borrower(String firstName, String lastName, int booksBorrowed, double ratePerBook) {
        this.firstName = firstName != null ? firstName : "";
        this.lastName = lastName != null ? lastName : "";
        this.booksBorrowed = booksBorrowed >= 0 ? booksBorrowed : 0;
        this.ratePerBook = ratePerBook >= 0 ? ratePerBook : 0.0;
        this.fine = 0.0;
        this.total = 0.0;
    }

    // Getters
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getBooksBorrowed() {
        return booksBorrowed;
    }

    public double getRatePerBook() {
        return ratePerBook;
    }

    public double getFine() {
        return fine;
    }
    
    public double getTotal() {
        return total;
    }

    // Setter
    public void setFine(double fine) {
        this.fine = fine >= 0 ? fine : 0.0;
    }
    
    // Calculate payment
    public void calculatePayment(int overdueDays) {
        total = booksBorrowed * ratePerBook;
        if (overdueDays > 5 && overdueDays <= 10) {
            total += fine + (total * 0.15); // Fine + 15% of base cost
        } else if (overdueDays > 10) {
            total += fine + (total * 0.25); // Fine + 25% of base cost
        }
    }
}