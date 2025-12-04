package librarymanagementsystem;

	import java.time.LocalDate;
	import java.time.format.DateTimeFormatter;
	import java.time.temporal.ChronoUnit;
	import java.util.ArrayList;
	import java.util.List;
	
	public class LibrarySystem {
	    private List<User> users;
	    private List<Book> books;
	    private List<Transaction> transactions;
	    private int transactionCounter;
	    
	    public LibrarySystem() {
	        users = new ArrayList<>();
	        books = new ArrayList<>();
	        transactions = new ArrayList<>();
	        transactionCounter = 1;
	    }
	    
	    // Add user to system
	    public void addUser(User user) {
	        users.add(user);
	    }
	    
	    // Add book to system
	    public void addBook(Book book) {
	        books.add(book);
	    }
	    
	    // Find user by ID
	    public User findUser(String userId) {
	        for (User user : users) {
	            if (user.getUserId().equals(userId)) {
	                return user;
	            }
	        }
	        return null;
	    }
	    
	    // Find book by ID
	    public Book findBook(String bookId) {
	        for (Book book : books) {
	            if (book.getBookId().equals(bookId)) {
	                return book;
	            }
	        }
	        return null;
	    }
	    
	    // Calculate due date based on user type
	    public String calculateDueDate(String borrowDate, User user) {
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	        LocalDate borrow = LocalDate.parse(borrowDate, formatter);
	        LocalDate due = borrow.plusDays(user.getMaxBorrowDays());
	        return due.format(formatter);
	    }
	    
	    // Borrow book method
	    public String borrowBook(String userId, String bookId, String borrowDate) {
	        // Validate user
	        User user = findUser(userId);
	        if (user == null) {
	            return "Error: User not found!";
	        }
	        
	        // Validate book
	        Book book = findBook(bookId);
	        if (book == null) {
	            return "Error: Book not found!";
	        }
	        
	        // Check book availability
	        if (!book.isAvailable()) {
	            return "Error: Book is not available!";
	        }
	        
	        // Calculate due date
	        String dueDate = calculateDueDate(borrowDate, user);
	        
	        // Create transaction
	        String transactionId = "T" + String.format("%03d", transactionCounter++);
	        Transaction transaction = new Transaction(transactionId, user, book, borrowDate, dueDate);
	        transactions.add(transaction);
	        
	        // Update book status
	        book.setStatus("Borrowed");
	        
	        return String.format("Success! Book '%s' borrowed by %s (%s)\nBorrow Date: %s\nDue Date: %s\nTransaction ID: %s",
	                book.getTitle(), user.getName(), user.getUserType(), borrowDate, dueDate, transactionId);
	    }
	    
	    // Calculate fine for overdue books
	    public double calculateFine(String dueDate, String returnDate, User user) {
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	        LocalDate due = LocalDate.parse(dueDate, formatter);
	        LocalDate returned = LocalDate.parse(returnDate, formatter);
	        
	        long daysOverdue = ChronoUnit.DAYS.between(due, returned);
	        
	        if (daysOverdue > 0) {
	            return daysOverdue * user.getFineRate();
	        }
	        return 0.0;
	    }
	    
	    // Return book method
	    public String returnBook(String bookId, String returnDate) {
	        // Find active transaction for this book
	        Transaction transaction = null;
	        for (Transaction t : transactions) {
	            if (t.getBook().getBookId().equals(bookId) && t.getReturnDate() == null) {
	                transaction = t;
	                break;
	            }
	        }
	        
	        if (transaction == null) {
	            return "Error: No active borrowing record found for this book!";
	        }
	        
	        // Calculate fine
	        double fine = calculateFine(transaction.getDueDate(), returnDate, transaction.getUser());
	        transaction.setReturnDate(returnDate);
	        transaction.setFine(fine);
	        
	        // Update book status
	        transaction.getBook().setStatus("Available");
	        
	        String result = String.format("Success! Book '%s' returned by %s\nReturn Date: %s\nDue Date: %s\n",
	                transaction.getBook().getTitle(), transaction.getUser().getName(), returnDate, transaction.getDueDate());
	        
	        if (fine > 0) {
	            result += String.format("OVERDUE! Fine: RM %.2f", fine);
	        } else {
	            result += "No fine. Returned on time.";
	        }
	        
	        return result;
	    }
	    
	    // Display all transactions
	    public void displayTransactions() {
	        System.out.println("\n=== All Transactions ===");
	        for (Transaction t : transactions) {
	            System.out.println("Transaction ID: " + t.getTransactionId());
	            System.out.println("User: " + t.getUser().getName() + " (" + t.getUser().getUserType() + ")");
	            System.out.println("Book: " + t.getBook().getTitle());
	            System.out.println("Borrow Date: " + t.getBorrowDate());
	            System.out.println("Due Date: " + t.getDueDate());
	            System.out.println("Return Date: " + (t.getReturnDate() != null ? t.getReturnDate() : "Not returned"));
	            System.out.println("Fine: RM " + String.format("%.2f", t.getFine()));
	            System.out.println("------------------------");
	        }
	    }
	}