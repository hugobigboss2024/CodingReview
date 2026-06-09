import java.util.Random;
public class ArrayDemo3 {
    public static void main(String[] args) {
        
        // 已知ARRAY数组中存储了4个整数{33,5,22,44,55}
        // Find the maximum
        int[] array = {33,5,22,44,55};
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        System.out.println("最大值是: " + max);

        // Find the minimum
        int min = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }
        System.out.println("最小值是: " + min);
        

        // Generate ten random numbers between 1 and 100 and store them in an array.
        // 1. 求出所有數據的總和
        Random rand = new Random();
        int[] randomNumbers = new int[10];
        for (int i = 0; i < randomNumbers.length; i++) {
            randomNumbers[i] = rand.nextInt(100) + 1; 
        }
        for (int i = 0; i < randomNumbers.length; i++) {
            System.out.println("隨機數字 " + (i + 1) + ": " + randomNumbers[i]);
        }
        int sum = 0;
        for (int i = 0; i < randomNumbers.length; i++) {
            sum += randomNumbers[i];
        }
        System.out.println("所有數據的總和是: " + sum);

        // 2. 求出所有數據的平均數
        double average = (double) sum / randomNumbers.length;
        System.out.println("所有數據的平均數是: " + average);

        // 3. 求出有多少個數據小於平均數
        int count = 0;
        for (int i = 0; i < randomNumbers.length; i++) {
            if (randomNumbers[i] < average) {
                count++;
            }
        }
        System.out.println("小於平均數的數據個數是: " + count);

        // The array {1,2,3,4,5} is swapped to {5,4,3,2,1,}
        int[] arr = {1,2,3,4,5};
        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println("交換後的數字 " + (i + 1) + ": " + arr[i]);
        }

        // The array {1,2,3,4,5} is shuffled.
        int[] arr2 = {1,2,3,4,5};
        Random r = new Random();
        for (int i = arr2.length - 1; i > 0; i--) {
            int j = r.nextInt(i + 1);
            int temp = arr2[i];
            arr2[i] = arr2[j];
            arr2[j] = temp;
        }
        for (int i = 0; i < arr2.length; i++) {
            System.out.println("洗牌後的數字 " + (i + 1) + ": " + arr2[i]);
        }

    }
}
