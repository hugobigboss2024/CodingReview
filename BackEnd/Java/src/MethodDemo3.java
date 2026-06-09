public class MethodDemo3 {
    public static void main(String[] args) {
        int result = getSum(5, 10, 15);
        System.out.println("Sum: " + result);

    }

    public static int getSum(int num1,int num2,int num3){
        int sum = num1 + num2 + num3;
        return sum;
    }

    
}
