package exam;

public class PassingEvery7 {
    public static void main(String[] args) {
        // 输出1到99之间的数字，但跳过所有能被7整除的数字或者包含7的数字

        for (int i = 1; i < 100; i++) {
            if (i % 7 == 0 || i / 10 == 7 || i % 10 == 7) {
                continue;
            }
            System.out.println(i);
        }
    }
}
