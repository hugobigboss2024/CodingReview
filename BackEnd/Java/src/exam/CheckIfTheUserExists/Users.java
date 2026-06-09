package exam.CheckIfTheUserExists;

public class Users {
    private String id;
    private String userName;
    private String password;

    public Users(){

    }
    public Users(String id, String userName, String password){
        this.id = id;
        this.userName = userName;
        this.password = password;
    }
    public String getId(){
        return id;
    }
    public String getUserName(){
        return userName;
    }
    public String getPassword(){
        return password;
    }
    public void setId(String id){
        this.id = id;
    }
    public void setUsserName(String userName){
        this.userName = userName;
    }
    public void setPassword(String password){
        this.password = password;
    }
}
