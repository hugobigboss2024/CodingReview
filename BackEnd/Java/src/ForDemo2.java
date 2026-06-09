public class ForDemo2 {
    public static void main(String[] args) {
        // 求和 : 1-5
        int sum = 0;
        for (int i = 1; i <= 5; i++) {
            sum += i;
        }
        System.out.println("sum = " + sum);

        // 1-100之间的偶数和
        int sum2 = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                sum2 += i;
            }
        }
        System.out.println("sum2 = " + sum2);

        // 兩個數字表示範圍，統計範圍內可以被3整除的數字的個數又可被5整除的數字的個數
        int num1 = 1;
        int num2 = 100;
        int num3 = 101;
        int num4 = 160;
        int count1 = 0;
        int count2 = 0;
        for (int i = num1; i <= num2; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                count1++;
            }
        }
        System.out.println("count1 = " + count1);

        for (int i = num3; i <= num4; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                count2++;
            }
        }
        System.out.println("count2 = " + count2);
        
    }
}
