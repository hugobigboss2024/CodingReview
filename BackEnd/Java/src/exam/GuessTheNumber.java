package exam;
import java.util.Random;
import java.util.Scanner;
public class GuessTheNumber {
    public static void main(String[] args) {
        // 猜数字游戏
        Random random = new Random();
        /*
        for(int i = 0; i < 100; i++) {
            int number = random.nextInt(100) + 1; 
            System.out.println("猜一个1-100之间的数字：");
            Scanner scanner = new Scanner(System.in);
            int guess = scanner.nextInt();
            if (guess > number) {
                System.out.println("太大了！");
            } else if (guess == number) {
                System.out.println("恭喜你，猜对了！");
            } else {
                System.out.println("很遗憾，猜错了！");
            }
        
        }
            */
            int number = random.nextInt(100) + 1; 
            Scanner sc = new Scanner(System.in);
        while (true) {
            int guess = sc.nextInt();
            if (guess > number) {
                System.out.println("太大了！");
            } else if (guess < number) {
                System.out.println("太小了！");
            } else {
                System.out.println("恭喜你，猜对了！");
                break;
            }
        }
    }
} 
