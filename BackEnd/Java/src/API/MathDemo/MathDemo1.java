package API.MathDemo;

public class MathDemo1 {

    public static void main(String[] args) {
        

        System.out.println(Math.abs(88));
        System.out.println(Math.abs(-88));

        // System.out.println(Math.absExact(-2147483648));
        // ceil 正數小數進1,
        System.out.println(Math.ceil(12.34));
        System.out.println(Math.ceil(12.54));
        System.out.println(Math.ceil(-12.34));
        System.out.println(Math.ceil(-12.54));
        // floor 小數正數去尾
        System.out.println(Math.floor(12.34));
        System.out.println(Math.floor(12.54));
        System.out.println(Math.floor(-12.34));
        System.out.println(Math.floor(-12.54));
        // round 四舍五入
        System.out.println(Math.round(12.34));
        System.out.println(Math.round(12.54));
        System.out.println(Math.round(-12.34));
        System.out.println(Math.round(-12.54));
        // max 獲取兩個整數的較大直
        System.out.println(Math.max(20,30));
        // min 獲取兩個整數的較小直
        System.out.println(Math.min(20,30));
        // pow 獲取a的b次冪
        System.out.println(Math.pow(2, 3));
        System.out.println(Math.pow(4, 0.5));
        System.out.println(Math.pow(2, -2));
        // sqrt 平方根
        System.out.println(Math.sqrt(4));
        // cbrt 立方根
        System.out.println(Math.cbrt(8));
        // random
        for (int i = 0; i < 10; i++) {
            System.out.println("random: " + Math.random());
        }
        System.out.println(Math.floor(Math.random() *100) + 1);

    }
}