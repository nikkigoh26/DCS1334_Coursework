package librarymanagementsystem;

public class Student extends User {
    public Student(String userID, String name) {
        super(userID, name);
    }
    
    @Override
    public double calculateFine(int daysOverdue) {
        return daysOverdue * 0.50; // RM 0.50 per day for students
    }
    
    @Override
    public int getMaxBorrowDays() {
        return 14; // 14 days for students
    }
}