import java.util.Scanner;

public class NumericalDecomposition {
    public static void main(String[] args) {
        // 數值分解
        Scanner sc = new Scanner(System.in);

        System.out.print("請輸入一個三位數: ");

        int num = sc.nextInt();

        int ge = num % 10;
        int shi = num / 10 % 10;
        int bai = num / 100 % 10;

        System.out.println("個位數: " + ge);
        System.out.println("十位數: " + shi);
        System.out.println("百位數: " + bai);

    }
}
