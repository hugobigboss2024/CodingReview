public class MethodDemo4 {
    public static void main(String[] args) {
        // 1. 
        int[] arr = {11, 22, 33, 44, 55};
        printArray(arr);
        // 2.
        int maxValue = getMax(arr);
        System.out.println("數組中的最大值是: " + maxValue);
        // 3.
        int target = 33;
        boolean found = contains(arr, target);
        System.out.println("數組中是否包含 " + target + ": " + found);
        // 4.
        int from = 1;
        int to = 3;
        int[] copiedArray = copyArray(arr, from, to);
        System.out.print("復制後的數組: ");
        printArray(copiedArray);

    }
    // 數組遍歷, EG: [11,22,33,44,55]
    public static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    // 數組最大值,再返回最大值
    public static int getMax(int[] arr) {
        int max = arr[0]; 
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i]; 
            }
        }
        return max; // 返回最大值
    }
    // 判斷數組中是否包含某個元素,返回結果
    public static boolean contains(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return true; 
            }
        }
        return false; 
    }
    // 復制數組,返回復制後的數組,頭尾不要
    public static int[] copyArray(int[] arr, int from, int to) {
        if (from < 0 || to >= arr.length || from > to) {
            throw new IllegalArgumentException("無效的範圍");
        }
        int[] copiedArray = new int[to - from + 1];
        for (int i = from; i <= to; i++) {
            copiedArray[i - from] = arr[i];
        }
        return copiedArray;
        
    }
    
}
