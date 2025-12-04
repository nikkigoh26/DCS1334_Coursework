package librarymanagementsystem;

public class Transaction {
	    private String transactionId;
	    private User user;
	    private Book book;
	    private String borrowDate;
	    private String dueDate;
	    private String returnDate;
	    private double fine;
	    
	    public Transaction(String transactionId, User user, Book book, String borrowDate, String dueDate) {
	        this.transactionId = transactionId;
	        this.user = user;
	        this.book = book;
	        this.borrowDate = borrowDate;
	        this.dueDate = dueDate;
	        this.returnDate = null;
	        this.fine = 0.0;
	    }
	    
	    public String getTransactionId() {
	        return transactionId;
	    }
	    
	    public User getUser() {
	        return user;
	    }
	    
	    public Book getBook() {
	        return book;
	    }
	    
	    public String getBorrowDate() {
	        return borrowDate;
	    }
	    
	    public String getDueDate() {
	        return dueDate;
	    }
	    
	    public String getReturnDate() {
	        return returnDate;
	    }
	    
	    public void setReturnDate(String returnDate) {
	        this.returnDate = returnDate;
	    }
	    
	    public double getFine() {
	        return fine;
	    }
	    
	    public void setFine(double fine) {
	        this.fine = fine;
	    }
	}