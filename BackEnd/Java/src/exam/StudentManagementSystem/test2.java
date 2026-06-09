package exam.StudentManagementSystem;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class test2{
    public static void main(String[] args) {

        ArrayList<User> users = new ArrayList<>();

        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
        System.out.println("Welcome to the Student Management System");
        System.out.println("Please enter your selection: 1.Login 2.Sign up 3.Forgot password");
        String choose = sc.next();

        switch (choose) {
            case "1" -> login(users);
            case "2" -> signUp(users);
            case "3" -> forgotPassword(users);
            case "4" -> {
                System.out.println("Exit");
                System.exit(0);
            }
            default -> System.out.println("Invalid selection. Please try again.");
        }
        }

        
    }

    public static void login(ArrayList<User> users){
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            System.out.println("Please enter your username: ");
            String username = sc.next();
            if(! contains(users, username)){
                System.out.println("Username not found. Please Sign up. ");
                return;
            }
            System.out.println("Please enter your password: ");
            String password = sc.next();
            while (true) {
                String verificationCode = VerificationCode();
                System.out.println("verification code: " + verificationCode);
                System.out.println("Please enter the verification code: ");
                String inputCode = sc.next();
                if(!verificationCode.equalsIgnoreCase(inputCode)){
                    System.out.println("Verification code is incorrect. Please try again. ");
                    continue;
                }else{
                    System.out.println("Verification code is correct.");
                    break;
                }            
            }
            User userInfo = new User(username, password, null, null);
            boolean result = checkUserInfo(userInfo, users);
            if(result){
                System.out.println("Login successfully. ");
                StudentSystem ss = new StudentSystem();
                ss.startStudentSystem();
                break;
            }else{
                System.out.println("Incorrect username or password. Please try again. ");
                if(i == 2){
                    System.out.println("You have entered incorrect username or password 3 times. Your account is locked. Please try again later. ");
                    return;
                }else{
                    System.out.println("You have " + (2 - i) + " more attempts. ");
                }
            }
        }

    }

    public static void signUp(ArrayList<User> users){
        User user = new User();
        String username;
        String password;
        String idNumber;
        String phoneNumber;
        Scanner sc = new Scanner(System.in);
        while (true) {
             System.out.println("Please enter the User Name: ");
             System.out.println("用戶名必須由字母和數字組成，且長度在3-15之間，必須包含至少一個字母");
             username = sc.next();
             boolean flag = checkUsername(username);
             if(!flag){
                System.out.println("Invalid username. Please try again. ");
                continue;
             }
             boolean isExist = contains(users, username);
                if(isExist){
                    System.out.println("Username " + username + " already exists. Please try again. ");
                    continue;
                }else{
                    user.setUsername(username);
                    break;
                }
        }
        while(true){
            System.out.println("Please enter the password: ");
            password = sc.next();
            System.out.println("Please enter the confirm password: ");
            String confirmPassword = sc.next();
            if(!password.equals(confirmPassword)){
                System.out.println("The two passwords do not match. Please try again. ");
                continue;
            }
            user.setPassword(password);
            break;
        }
        while(true){
            System.out.println("Please enter your ID number: ");
            System.out.println("長度8位,不能以0開頭,頭7位必須都是數字,最後一位必須是大寫字母");
            idNumber = sc.next();
            boolean flag = checkIdNumber(idNumber);
            if(flag){
                user.setIdNumber(idNumber);
                break;
            }else{
                System.out.println("Invalid ID number. Please try again. ");
                continue;
            }
        }
        while (true) {
            System.out.println("Please enter your phone number: ");
            System.out.println("長度8位,不能以0開頭,必須都是數字");
            phoneNumber = sc.next();
            boolean flag = checkPhoneNumber(phoneNumber);
            if(flag){
                user.setPhoneNumber(phoneNumber);
                break;
            }else{
                System.out.println("Invalid phone number. Please try again. ");
                continue;
            }
        }
        users.add(user);
        System.out.println("Sign up successfully. ");
        printUser(users);

    }

    public static void forgotPassword(ArrayList<User> users){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter your username: ");
        String username = sc.next();
        if(! contains(users, username)){
            System.out.println("Username not found. Please Sign up. ");
            return;
        }
        System.out.println("Please enter your ID number: ");
        String idNumber = sc.next();
        System.out.println("Please enter your phone number: ");
        String phoneNumber = sc.next();

        int index = findIndex(users, username);
        User user = users.get(index);
        if(!(user.getIdNumber().equals(idNumber) && user.getPhoneNumber().equals(phoneNumber))){
            System.out.println("ID number or phone number is incorrect. Please try again. ");
            return;
        }
        String newPassword;
        while (true) {
            System.out.println("Please enter your new password: ");
            newPassword = sc.next();
            System.out.println("Please enter the confirm password: ");
            String confirmPassword = sc.next();
            if(newPassword.equals(confirmPassword)){
                System.out.println("Password reset successfully. ");
                break;
            }else{
                System.out.println("The two passwords do not match. Please try again. ");
                continue;
            }
        }
        user.setPassword(newPassword);


    }

    public static boolean checkUsername(String username){
        int len = username.length();
        if(username == null || username.equals("") || len < 3 || len > 15){
            return false;
        }
        for(int i = 0; i < username.length(); i++){
            char c = username.charAt(i);
            if(!((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') ||(c >= '0' && c <= '9'))){
                return false;
            }
        }
        int count = 0;
        for(int i = 0; i < username.length(); i++){
            char c = username.charAt(i);
            if((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')){
                count++;
                break;
            }
        }
        return count > 0;
    }

    public static boolean contains(ArrayList<User> users, String username){
        for(int i = 0; i < users.size(); i++){
            User user = users.get(i);
            if(user.getUsername().equals(username)){
                return true;
            }
        }
        return false;
    }

    public static boolean checkIdNumber(String idNumber){
        if(idNumber.length() != 8 || idNumber.startsWith("0")){
            return false;
        }
        for(int i = 0; i < idNumber.length() -1; i++){
            char c = idNumber.charAt(i);
            if(!(c >= '0' && c <= '9')){
                return false;
            }
        }
        char lastChar = idNumber.charAt(idNumber.length() - 1);
        if(lastChar >= 'A' && lastChar <= 'Z'){
            return true;
        }else{
            return false;
        }
    }

    public static boolean checkPhoneNumber(String phoneNumber){
        if(phoneNumber.length() != 8 || phoneNumber.startsWith("0")){
            return false;
        }
        for(int i = 0; i < phoneNumber.length(); i++){
            char c = phoneNumber.charAt(i);
            if(!(c >= '0' && c <= '9')){
                return false;
            }
        }
        return true;
    }

    public static void printUser(ArrayList<User> users){
        for(int i = 0; i < users.size(); i++){
            User user = users.get(i);
            System.out.println("Username: " + user.getUsername() + ", Password: " + user.getPassword() + ", ID Number: " + user.getIdNumber() + ", Phone Number: " + user.getPhoneNumber());
        }
    }

    public static String VerificationCode(){
        ArrayList<Character> list = new ArrayList<>();
        for(int i = 0; i < 26; i++){
            list.add((char)('a' + i));
            list.add((char)('A' + i));
        }
        StringBuilder sb = new StringBuilder();
        Random r = new Random();
        for(int i = 0; i < 4; i++){
            int index = r.nextInt(list.size());
            char c = list.get(index);
            sb.append(c);
        }
        int num = r.nextInt(10);
        sb.append(num);
        char[] arr = sb.toString().toCharArray();
        int randomIndex1 = r.nextInt(arr.length);
        char temp = arr[randomIndex1];
        arr[randomIndex1] = arr[arr.length - 1];
        arr[arr.length - 1] = temp;
        return new String(arr);
    }

    public static boolean checkUserInfo(User userInfo, ArrayList<User> users){
        for(int i = 0; i < users.size(); i++){
            User user = users.get(i);
            if(user.getUsername().equals(userInfo.getUsername()) && user.getPassword().equals(userInfo.getPassword())){
                return true;
            }
        }
        return false;
    }

    public static int findIndex(ArrayList<User> users, String username){
        for(int i = 0; i < users.size(); i++){
            User user = users.get(i);
            if(user.getUsername().equals(username)){
                return i;
            }
        }
        return -1;
    }
}