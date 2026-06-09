public class TernaryoperatorDemo1 {
    public static void main(String[] args) {
        // 使用三元運算子比較兩個數字的大小

        int num1 = 10;
        int num2 = 20;
        System.out.println((num1 > num2) ? num1 : num2);

        int max = (num1 > num2) ? num1 : num2;
        System.out.println("較大的數字是: " + max);

        int weight1 = 150;
        int weight2 = 120;
        System.out.println((weight1 > weight2) ? "體重較重的是: " + weight1 : "體重較重的是: " + weight2);

        int height1 = 150;
        int height2 = 210;
        int height3 = 165;

        int temp = (height1 > height2) ? height1 : height2;
        int tallest = (temp > height3) ? temp : height3;
        System.out.println("最高的身高是: " + tallest);

        /* 運算符優先順序
         * 1. 邏輯運算符 (&&, ||)
         * 2. 比較運算符 (>, <, >=, <=, ==, !=)
         * 3. 算術運算符 (+, -, *, /, %)
         * 4. 三元運算子 (?:)
         */

    }
}
