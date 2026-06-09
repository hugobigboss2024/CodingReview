package exam.StudentManagementSystem;

public class User {
    private String username;
    private String password;
    private String IdNumber;
    private String phoneNumber;
    
    public User(){
        
    }
    public User(String username, String password, String IdNumber, String phoneNumber){
        this.username = username;
        this.password = password;
        this.IdNumber = IdNumber;
        this.phoneNumber = phoneNumber;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getIdNumber() {
        return IdNumber;
    }
    public void setIdNumber(String IdNumber) {
        this.IdNumber = IdNumber;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    

}
