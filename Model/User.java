package Model; 

public class User{

    private static User instance;
    private int userId;
    private String username;
    private String role;
    private String userPassword;
    private String status;

    public User(int userId, String username, String userPassword, String role, String status) {
        this.userId = userId;
        this.username = username;
        this.userPassword = userPassword;
        this.role = role;
        this.status = status;
    }
    public User(int userId, String username, String userPassword, String role) {
        this.userId = userId;
        this.username = username;
        this.userPassword = userPassword;
        this.role = role;
       
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

  
    private User() {
    }

    public static User getInstance() {
        if (instance == null) {
            instance = new User();
        }
        return instance;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    // Method to clear the session on logout
    public void clearSession() {
        userId = 0; // Or -1, or null if using Integer
        username = null;
        role = null;
    }
    
    public User(String role, String status) {
        
        this.role = role;
        this.status = status;
    }
    
   @Override
    public String toString() {
    return role ;
    }
}