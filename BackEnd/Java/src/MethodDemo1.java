public class MethodDemo1 {
    public static void main(String[] args) {
        // 調用方法
        playGame();
        // 調用方法getSum
        getSum();

    }
    // 定義一个方法
    public static void playGame() {
        System.out.println("login success");
        System.out.println("play game");
        System.out.println("logout");
    }

    // 定義一个方法getSum，計算兩個數的和
    public static void getSum(){
        int a = 10;
        int b = 20;
        int sum = a + b;
        System.out.println("sum = " + sum);
    }
}
