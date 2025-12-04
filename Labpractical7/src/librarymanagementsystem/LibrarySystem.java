package librarymanagementsystem;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class LibrarySystem {
    private List<Book> books;
    private List<User> users;
    
    public LibrarySystem() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }
    
    public void addBook(Book book) {
        books.add(book);
    }
    
    public void addUser(User user) {
        users.add(user);
    }
    
    public void listBook() {
        System.out.println("\n=== Library Book List ===");
        for (Book book : books) {
            System.out.println(book.getDetails());
            System.out.println("------------------------");
        }
    }
    
    public void listUsers() {
        System.out.println("\n=== Library Users ===");
        for (User user : users) {
            String userType = (user instanceof Student) ? "Student" : "Lecturer";
            System.out.println("User ID: " + user.getUserID() + 
                             "\nName: " + user.getName() + 
                             "\nType: " + userType);
            System.out.println("------------------------");
        }
    }
    
    public Book findBook(String bookID) {
        for (Book book : books) {
            if (book.getBookID().equals(bookID)) {
                return book;
            }
        }
        return null;
    }
    
    public User findUser(String userID) {
        for (User user : users) {
            if (user.getUserID().equals(userID)) {
                return user;
            }
        }
        return null;
    }
    
    public String calculateDueDate(String borrowDate, User user) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate borrow = LocalDate.parse(borrowDate, formatter);
        LocalDate due = borrow.plusDays(user.getMaxBorrowDays());
        return due.format(formatter);
    }
}