package Algorithm;

public class BinarySearch {
    public static void main(String[] args) {
        // (折半/二分)查找
        // 定義min(最小索引) max(最大索引) mid(中間值索引,(min+max)/2 = mid)
        int[] arr = {7,23,79,81,103,127,131,147};
        int search1 = 23;
        int search2 = 147;
        System.out.println("23 " + binarySearch(arr, search1));
        System.out.println("147 " + binarySearch(arr, search2));
        System.out.println("23 " + binarySearchV2(arr, search1));
        System.out.println("147 " + binarySearchV2(arr, search2));

    }
    public static int binarySearchV2(int[] arr, int num){
        int min = 0;
        int max = arr.length - 1;
        while (true) {
            if(min > max){
                return -1;
            }
            // 改進
            int mid = min + (num - arr[min]) / (arr[max] - arr[min]) * (max - min);
            if(arr[mid] > num){
                max = mid - 1;
            }else if(arr[mid] < num){
                min = mid + 1;
            }else{
                return mid;
            }
        }
    }
    public static int binarySearch(int[] arr, int num){
        int min = 0;
        int max = arr.length - 1;
        while (true) {
            if(min > max){
                return -1;
            }
            int mid = (min + max) / 2;
            if(arr[mid] > num){
                max = mid - 1;
            }else if(arr[mid] < num){
                min = mid + 1;
            }else{
                return mid;
            }
        }
        /*
        int min = 0;
        int max = arr.length - 1;
        int mid = (min + max) / 2;
        if(arr[mid] == num){
            return mid;
        }else if(arr[mid] > num){
            for (int i = 0; i < mid; i++) {
                if(arr[i] == num){
                    return i;
                }
            }
        }else{
            for (int i = mid + 1; i < arr.length; i++) {
                if(arr[i] == num){
                    return i;
                }
            }
        }
        return -1;
        */
        
    }
}
