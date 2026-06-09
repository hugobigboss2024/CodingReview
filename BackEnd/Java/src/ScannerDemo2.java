import java.util.Scanner;

public class ScannerDemo2 {
    public static void main(String[] args) {
        // Scanner輸入兩個整數,求出他們的和再print出來
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter two integers: ");

        int i1 = sc.nextInt();
        int i2 = sc.nextInt();

        int sum = i1 + i2;

        System.out.println("The sum is: " + sum);
    }
}
