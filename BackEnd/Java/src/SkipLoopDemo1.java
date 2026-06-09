public class SkipLoopDemo1 {
    public static void main(String[] args) {
        // continue用于跳过当前循环中的某些代码，继续下一次循环
        for (int i = 0; i < 10; i++) {
            if (i == 5) {
                continue;
            }
            System.out.println(i);
        }
        // break用于跳出当前循环，结束循环的执行
        for (int i = 0; i < 10; i++) {
            if (i == 5) {
                break;
            }
            System.out.println(i);
        }
        


    }
}
