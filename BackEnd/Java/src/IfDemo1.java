import java.util.Scanner;

public class IfDemo1 {
    public static void main(String[] args) {
        // 輸入數字,如果數值大過9,則輸出"大"
        Scanner sc = new Scanner(System.in);
        System.out.print("請輸入一個數字: ");
        int num = sc.nextInt();
        if (num > 9) {
            System.out.println("大");
        }
        
    }
}
