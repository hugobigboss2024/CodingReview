package exam;
import java.util.Scanner;
import java.util.Random;

public class SimulatedDoubleColorBall {
    public static void main(String[] args) {
        // 6個號碼的紅球和1個號碼的藍球組成一注彩票
        // 紅球號碼範圍為1-33，藍球號碼範圍為1-16
        int[] arr = createNumbers();
        int[] userNumbers = userInputNumber();
        int redCount = 0;
        int blueCount = 0;
        for (int i = 0; i < userNumbers.length-1; i++) {
            for (int j = 0; j < arr.length-1; j++) {
                if (userNumbers[i] == arr[j]) {
                    redCount++;
                    break;
                }
            }
        }
        int blueBall = userNumbers[userNumbers.length -1];
        if(blueBall == arr[arr.length -1]) {
            blueCount++;
        }
        System.out.println("中獎號碼為：");
        for (int i = 0; i < arr.length-1; i++) {
            System.out.print(arr[i] + " ");
        }        System.out.println("| " + arr[arr.length -1]);
        System.out.println("您輸入的號碼為：");
        for (int i = 0; i < userNumbers.length-1; i++) {
            System.out.print(userNumbers[i] + " ");
        }        System.out.println("| " + userNumbers[userNumbers.length -1]);
        System.out.println("您中了" + redCount + "個紅球和" + blueCount + "個藍球");

        if(redCount == 6 && blueCount == 1) {
            System.out.println("恭喜您中了頭獎！");
        } else if(redCount == 6) {
            System.out.println("恭喜您中了二獎！");
        } else if(redCount == 5 && blueCount == 1) {
            System.out.println("恭喜您中了三獎！");
        } else if((redCount == 5) || (redCount == 4 && blueCount == 1)) {
            System.out.println("恭喜您中了四獎！");
        } else if((redCount == 4) || (redCount == 3 && blueCount == 1)) {
            System.out.println("恭喜您中了五獎！");
        } else if((redCount == 2 && blueCount == 1) || (redCount == 1 && blueCount == 1) || (blueCount == 1)) {
            System.out.println("恭喜您中了六獎！");
        } else {
            System.out.println("很遺憾，您沒有中獎！");
        }
    }
    public static int[] userInputNumber(){
        int[] numbers = new int[7];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 6; i++) {
            System.out.println("請輸入第" + (i + 1) + "個紅球號碼（1-33）：");
            int redBall = sc.nextInt();
            if(redBall >= 1 && redBall <= 33) {
                boolean flag = contains(numbers, redBall);
                if(!flag) {
                    numbers[i] = redBall;
                    i++;
                } else {
                    System.out.println("紅球號碼已存在，請重新輸入！");
                }
            } else {
                System.out.println("紅球號碼不合法，請重新輸入！");
            }
        }
        System.out.println("請輸入藍球號碼（1-16）：");
        int blueBall = sc.nextInt();
        if(blueBall >= 1 && blueBall <= 16) {
            numbers[numbers.length -1] = blueBall;
        } else {
            System.out.println("藍球號碼不合法，請重新輸入！");
        }
        return numbers;
    }
    public static int[] createNumbers() {
        int[] numbers = new int[7];
        Random r = new Random();
        for (int i = 0; i < 6;) {
            int redBall = r.nextInt(33) + 1; 
            boolean flag = contains(numbers, redBall);
            if(!flag) {
                numbers[i] = redBall;
                i++;
            } 

        }
        int blueBall = r.nextInt(16) + 1; 
        numbers[numbers.length -1] = blueBall;
        return numbers;
    }
    public static boolean contains(int[] arr, int number) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == number) {
                return true;
            }
        }
        return false;

    }
}
