package librarymanagementsystem;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public abstract class User {
    protected String userID;
    protected String name;
    
    public User(String userID, String name) {
        this.userID = userID;
        this.name = name;
    }
    
    public String getUserID() {
        return userID;
    }
    
    public String getName() {
        return name;
    }
    
    // Abstract method for polymorphism
    public abstract double calculateFine(int daysOverdue);
    
    public abstract int getMaxBorrowDays();
    
    public String borrowBook(Book book, String borrowDate, LibrarySystem library) {
        if (!book.isAvailable()) {
            return "Error: Book is not available!";
        }
        
        book.setAvailability(false);
        String dueDate = library.calculateDueDate(borrowDate, this);
        
        return "Book borrowed successfully!\nBorrow Date: " + borrowDate + 
               "\nDue Date: " + dueDate;
    }
    
    public String returnBook(Book book, String returnDate, String dueDate) {
        book.setAvailability(true);
        
        // Calculate if overdue
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate due = LocalDate.parse(dueDate, formatter);
        LocalDate returned = LocalDate.parse(returnDate, formatter);
        
        long daysOverdue = ChronoUnit.DAYS.between(due, returned);
        
        String result = "Book returned successfully!\nReturn Date: " + returnDate + "\n";
        
        if (daysOverdue > 0) {
            double fine = calculateFine((int) daysOverdue);
            result += "OVERDUE by " + daysOverdue + " days\nFine: RM " + String.format("%.2f", fine);
        } else {
            result += "Returned on time. No fine.";
        }
        
        return result;
    }
}