package exam;

import java.util.Scanner;

public class SellingAirplaneTickets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("請輸入機票價格：");
        int price = sc.nextInt();
        System.out.print("請輸入購買機票的月份：");
        int month = sc.nextInt();
        System.out.print("請輸入購買機票的等級(頭等0 經濟1)：");
        int level = sc.nextInt();

        if (month >= 5 && month <= 10) {
            price = getPrice(price, level, 0.9, 0.85);
        } else if((month >= 1 && month <= 4) || (month >= 11 && month <= 12)) {
            price = getPrice(price, level, 0.7, 0.65);
        } else {
            System.out.println("月份輸入錯誤，請輸入1-12之間的數字");
        }
        System.out.println("最終機票價格：" + price);
    }

    public static int getPrice(int price, int level, double v0, double v1) {
        if(level == 0) {
            price = (int)(price * v0);
        } else if (level == 1) {
            price = (int)(price * v1);
        } else {
            System.out.println("等級輸入錯誤，請輸入0或1");
        }
        return price;
        
    }
}
