package librarymanagementsystem;

public class Main {
	    public static void main(String[] args) {
	        LibrarySystem library = new LibrarySystem();
	        
	        // Add users (demonstrating polymorphism)
	        User student1 = new Student("S001", "Alice Tan");
	        User student2 = new Student("S002", "Bob Lee");
	        User lecturer1 = new Lecturer("L001", "Dr. Chen");
	        
	        library.addUser(student1);
	        library.addUser(student2);
	        library.addUser(lecturer1);
	        
	        // Add books
	        Book book1 = new Book("B001", "Data Structures and Algorithms", "John Doe");
	        Book book2 = new Book("B002", "Introduction to Java Programming", "Jane Smith");
	        Book book3 = new Book("B003", "Cloud Computing Essentials", "Mark Johnson");
	        
	        library.addBook(book1);
	        library.addBook(book2);
	        library.addBook(book3);
	        
	        System.out.println("=== Library Management System ===\n");
	        
	        // Test borrowing books
	        System.out.println(library.borrowBook("S001", "B001", "2024-01-15"));
	        System.out.println("\n" + library.borrowBook("L001", "B002", "2024-01-20"));
	        System.out.println("\n" + library.borrowBook("S002", "B003", "2024-02-01"));
	        
	        // Test returning books
	        System.out.println("\n\n=== Returning Books ===\n");
	        System.out.println(library.returnBook("B001", "2024-01-25")); // On time
	        System.out.println("\n" + library.returnBook("B002", "2024-03-01")); // Overdue
	        System.out.println("\n" + library.returnBook("B003", "2024-02-20")); // Overdue
	        
	        // Display all transactions
	        library.displayTransactions();
	        
	        // Demonstrate polymorphism
	        System.out.println("\n=== Polymorphism Demo ===");
	        System.out.println("Student max borrow days: " + student1.getMaxBorrowDays());
	        System.out.println("Student fine rate: RM " + student1.getFineRate());
	        System.out.println("Lecturer max borrow days: " + lecturer1.getMaxBorrowDays());
	        System.out.println("Lecturer fine rate: RM " + lecturer1.getFineRate());
	    }
	}