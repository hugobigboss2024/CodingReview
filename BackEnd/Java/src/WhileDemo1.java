public class WhileDemo1 {
    public static void main(String[] args) {
        
        // 打印1-100
        int i = 1;
        while (i <= 100) {
            System.out.println(i);
            i++;
        }

        double height = 8844430;

        double paper = 0.1;

        int count = 0;

        while (paper < height) {
            paper *= 2;
            count++;
        }
        System.out.println("count = " + count);


        // while循环-力扣算法
        // 回文數
        //int x1 = 12345;
        int x1 = 12321;
        int temp = x1;
        int num = 0;
        
        while (x1 != 0) {
            int ge = x1 % 10;
            x1 = x1 / 10;
            num = num * 10 + ge;

        }
        System.out.println("num = " + num);
        System.out.println("是回文数吗？" + (num == temp));

        // 求商和余数,不使用乘法、除法和取模运算符
        int a = 100;
        int b = 10;
        int quotient = 0;
        while (a >= b) {
            a -= b;
            quotient++;
        }
        System.out.println("商 = " + quotient);
        System.out.println("余数 = " + a);


    }
}
