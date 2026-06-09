package exam;
import java.util.Scanner;
public class FindPrimeNumbers {
    public static void main(String[] args) {
        // 輸送一個整數x,判斷x是否為質數
        Scanner sc = new Scanner(System.in);
        System.out.print("請輸入一個整數: ");
        int x = sc.nextInt();
        boolean isPrime = true;
        for (int i = 2; i < x; i++) {
            if (x % i == 0) {
                isPrime = false;
                break;
            }
        }
        if (isPrime) {
            System.out.println(x + " 是質數");
        } else {
            System.out.println(x + " 不是質數");
        }

    }
}
