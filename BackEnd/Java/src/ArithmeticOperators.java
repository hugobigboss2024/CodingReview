public class ArithmeticOperators {
    public static void main(String[] args) {
        //算術運算符

        //隱式轉換
        int a = 10;
        double b = a; // int 轉換為 double
        System.out.println("b: " + b); 
        //顯式轉換
        double c = 3.14;
        int d = (int) c; // double 轉換為 int
        System.out.println("d: " + d);

        //強制轉換
        double e = 5.99;
        int f = (int) e; // double 轉換為 int，會捨去小數部分
        System.out.println("f: " + f);
        byte b1 = 10;
        byte b2 = 20;
        byte result = (byte) (b1 + b2);
        System.out.println("result: " + result); 

    }
}
