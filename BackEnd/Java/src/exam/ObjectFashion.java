package exam;
import java.util.Random;
import java.util.Scanner;

public class ObjectFashion {
    public static void main(String[] args) {
        // 輸入兩個數字表示你和對像的髦度(1-10)，判斷你和對像的髦度差距，如果時髦度大於你的對像，則輸出"true"，如果時髦度小於你的對像，則輸出"false"。
        Scanner scanner = new Scanner(System.in);
        System.out.print("請輸入你的髦度(1-10): ");
        int yourFashion = scanner.nextInt();
        Random random = new Random();
        int objectFashion = random.nextInt(10) + 1; 
        System.out.println("對像的髦度是: " + objectFashion);
        System.out.println(yourFashion > objectFashion);
    }
}
