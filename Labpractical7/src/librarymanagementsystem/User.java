package librarymanagementsystem;

public abstract class User {
    protected String userId;
    protected String name;
    protected String userType;
    
    public User(String userId, String name, String userType) {
        this.userId = userId;
        this.name = name;
        this.userType = userType;
    }
    
    public String getUserId() {
        return userId;
    }
    
    public String getName() {
        return name;
    }
    
    public String getUserType() {
        return userType;
    }
    
    public abstract int getMaxBorrowDays();
    public abstract double getFineRate();
}