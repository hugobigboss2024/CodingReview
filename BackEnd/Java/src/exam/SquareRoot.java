package exam;

public class SquareRoot {
    public static void main(String[] args) {
        // 一個大於2的整數x計算和返回x的平方根,結囝只保留整數部分
        int x = 10;
        for (int i = 1; i <= x; i++) {
            if (i * i == x) {
                System.out.println("The square root of " + x + " is: " + i);
                break;
            }else if (i * i > x) {
                System.out.println("The square root of " + x + " is: " + (i - 1));
                break;
            }
        }
    }
}
