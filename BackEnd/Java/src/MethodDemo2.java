public class MethodDemo2 {
    public static void main(String[] args) {

        getSum(100, 200);
        int one = 1;
        int two = 2;
        getSum(one, two);

        
    }

    // 帶有參數的方法
    public static void getSum(int a, int b) {
        int sum = a + b;
        System.out.println("Sum: " + sum);
    }
}
