package ExceptionDemo;

import java.util.Scanner;

public class ExceptionDemo4 {
    public static void main(String[] args) {
        // 自定義異常
        Scanner sc = new Scanner(System.in);
        GirlFriend gf = new GirlFriend();
        while (true) {
            try {
                System.out.println("input gf name");
                String name = sc.nextLine();
                gf.setName(name);
                System.out.println("input gf age");
                String agestr = sc.nextLine();
                int age = Integer.parseInt(agestr);
                gf.setAge(age);
                break;
            } catch (NumberFormatException e) {
                e.printStackTrace();
            } catch (NameFormatException e) {
                e.printStackTrace();
            } catch (AgeFormatException e) {
                e.printStackTrace();
            }
        }
    }
}
