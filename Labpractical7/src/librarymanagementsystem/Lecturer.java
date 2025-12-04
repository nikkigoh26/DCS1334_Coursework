package librarymanagementsystem;

public class Lecturer extends User {
    public Lecturer(String userID, String name) {
        super(userID, name);
    }
    
    @Override
    public double calculateFine(int daysOverdue) {
        return daysOverdue * 1.00; // RM 1.00 per day for lecturers
    }
    
    @Override
    public int getMaxBorrowDays() {
        return 30; // 30 days for lecturers
    }
}
