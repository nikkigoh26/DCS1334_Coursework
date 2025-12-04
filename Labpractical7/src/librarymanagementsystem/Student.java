package librarymanagementsystem;

public class Student extends User {
	    public Student(String userId, String name) {
	        super(userId, name, "Student");
	    }
	    
	    @Override
	    public int getMaxBorrowDays() {
	        return 14; // Students can borrow for 14 days
	    }
	    
	    @Override
	    public double getFineRate() {
	        return 0.50; // RM 0.50 per day
	    }
	}