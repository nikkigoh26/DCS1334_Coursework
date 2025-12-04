package librarymanagementsystem;

public class Main {
    public static void main(String[] args) {
        LibrarySystem library = new LibrarySystem();
        
        // Add books
        Book book1 = new Book("B001", "Data Structures and Algorithms", "John Doe");
        Book book2 = new Book("B002", "Introduction to Java Programming", "Jane Smith");
        Book book3 = new Book("B003", "Cloud Computing Essentials", "Mark Johnson");
        
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        
        // Add users (demonstrating polymorphism)
        User student1 = new Student("S001", "Alice Tan");
        User student2 = new Student("S002", "Bob Lee");
        User lecturer1 = new Lecturer("L001", "Dr. Chen");
        
        library.addUser(student1);
        library.addUser(student2);
        library.addUser(lecturer1);
        
        System.out.println("=== Cloud-Based Library Management System ===\n");
        
        // List all books and users
        library.listBook();
        library.listUsers();
        
        // Test borrowing books
        System.out.println("\n=== Borrowing Books ===\n");
        System.out.println(student1.borrowBook(book1, "2024-01-15", library));
        System.out.println("\n" + lecturer1.borrowBook(book2, "2024-01-20", library));
        System.out.println("\n" + student2.borrowBook(book3, "2024-02-01", library));
        
        // Test returning books
        System.out.println("\n\n=== Returning Books ===\n");
        System.out.println(student1.returnBook(book1, "2024-01-25", "2024-01-29")); // On time
        System.out.println("\n" + lecturer1.returnBook(book2, "2024-03-01", "2024-02-19")); // Overdue
        System.out.println("\n" + student2.returnBook(book3, "2024-02-20", "2024-02-15")); // Overdue
        
        // Show updated book list
        library.listBook();
        
        // Demonstrate polymorphism
        System.out.println("\n=== Polymorphism Demonstration ===");
        System.out.println("Student fine for 5 days overdue: RM " + 
                         String.format("%.2f", student1.calculateFine(5)));
        System.out.println("Lecturer fine for 5 days overdue: RM " + 
                         String.format("%.2f", lecturer1.calculateFine(5)));
        System.out.println("\nStudent max borrow days: " + student1.getMaxBorrowDays());
        System.out.println("Lecturer max borrow days: " + lecturer1.getMaxBorrowDays());
    }
}