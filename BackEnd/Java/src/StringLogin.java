import java.util.Scanner;

public class StringLogin {
    public static void main(String[] args) {
        
        String rightUsername = "root";
        String rightPassword = "password";

        Scanner sc = new Scanner(System.in);

        for(int i = 3; i > 0; i--) {
            System.out.print("Enter username: ");
            String UserName = sc.next();
            System.out.print("Enter password: ");
            String Password = sc.next();

        if (UserName.equals(rightUsername) && Password.equals(rightPassword)) {
            System.out.println("Login successful!");
        } else {
            if(i == 1){
                System.out.print("Login failed !!!!!!!!!!!!");
            }else{
                System.out.println("Login failed! You have" + (i - 1) + "times");
            }
        }
        }
    }
}
