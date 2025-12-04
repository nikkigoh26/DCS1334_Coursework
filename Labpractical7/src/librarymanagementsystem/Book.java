package librarymanagementsystem;

public class Book {
	    private String bookId;
	    private String title;
	    private String author;
	    private String status; // "Available" or "Borrowed"
	    
	    public Book(String bookId, String title, String author) {
	        this.bookId = bookId;
	        this.title = title;
	        this.author = author;
	        this.status = "Available";
	    }
	    
	    public String getBookId() {
	        return bookId;
	    }
	    
	    public String getTitle() {
	        return title;
	    }
	    
	    public String getAuthor() {
	        return author;
	    }
	    
	    public String getStatus() {
	        return status;
	    }
	    
	    public void setStatus(String status) {
	        this.status = status;
	    }
	    
	    public boolean isAvailable() {
	        return status.equals("Available");
	    }
	}
