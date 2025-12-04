package librarymanagementsystem;

public class Lecturer extends User {
	    public Lecturer(String userId, String name) {
	        super(userId, name, "Lecturer");
	    }
	    
	    @Override
	    public int getMaxBorrowDays() {
	        return 30; // Lecturers can borrow for 30 days
	    }
	    
	    @Override
	    public double getFineRate() {
	        return 1.00; // RM 1.00 per day
	    }
	}
