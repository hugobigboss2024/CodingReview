import java.util.Scanner;

public class ScannerDemo1 {
    public static void main(String[] args) {
        // Scanner基本使用
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter an integer: ");

        int i = sc.nextInt();

        System.out.println("You entered: " + i);

    }
}