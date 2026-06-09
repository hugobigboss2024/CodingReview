import java.util.Scanner;

public class IfElseDemo1 {
    public static void main(String[] args) {
        // if + else

        // 輸入一個數字，表示身上的錢，判斷你是否有足夠的錢買一杯咖啡(50元)，如果有足夠的錢，則輸出"你可以買咖啡"，如果沒有足夠的錢，則輸出"你沒有足夠的錢買咖啡"。
        Scanner sc = new Scanner(System.in);
        System.out.print("請輸入你身上的錢: ");
        int money = sc.nextInt();
        if (money >= 50) {
            System.out.println("你可以買咖啡");
        } else {
            System.out.println("你沒有足夠的錢買咖啡");
        }
    }
}
