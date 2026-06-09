package exam;

import java.util.Scanner;

public class MultiplesOf6Or6 {
    public static void main(String[] args) {
        // 輸入兩個數字，判斷該數字是否是其中一個6或它們的和是6的倍數，如果是則輸出"true"，否則輸出"false"。
        Scanner sc = new Scanner(System.in);
        System.out.print("請輸入第一個數字: ");
        int a = sc.nextInt();
        System.out.print("請輸入第二個數字: ");
        int b = sc.nextInt();    
        System.out.println(a == 6 || b == 6 || (a + b) % 6 == 0);
    }
}
