package Algorithm;

public class RecursiveAlgorithm {
    public static void main(String[] args) {
        // 遞歸算法
        System.out.println(getSum(100));

        System.out.println(getFactorial(5));
    }
    public static int getSum(int num){
        if(num == 1){
            return 1;
        }
        return num + getSum(num - 1);
    }
    // 5的階乘
    public static int getFactorial(int num){
        if(num == 1){
            return 1;
        }
        return num * getFactorial(num - 1);
    }
}
