package Algorithm;

import java.util.Random;

public class QuickSort {
    public static void main(String[] args) {
        // 快速排序

        int[] arr = {6,1,2,7,9,3,4,5,10,8};

        long start1 = System.currentTimeMillis();
        quickSort(arr, 0, arr.length -1);
        long end1 = System.currentTimeMillis();
        System.out.println("test 1 " + (end1 - start1));
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + ", ");
        }
        

        // 一百萬個數據測試
        int[] arr1 = new int[1000000];
        Random r = new Random();
        for (int i = 0; i < arr1.length; i++) {
            arr1[i] = r.nextInt();
        }
        long start2 = System.currentTimeMillis();
        quickSort(arr1, 0, arr1.length -1);
        long end2 = System.currentTimeMillis();
        System.out.println("test 2 " + (end2 - start2));

    }

    public static void quickSort(int[] arr, int i, int j){
        int start = i + 1;
        int end = j;

        if(start > end){
            return ;
        }

        // 必須先找end再找start,不可以先找start
        int baseNumber = arr[i];
        while (start != end) {
            while (true) {
                if(end <= start || arr[end] < baseNumber){
                    break;
                }
                end--;
            }
            while (true) {
                if(end <= start || arr[start] > baseNumber){
                    break;
                }
                start++;
            }
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
        }
        int temp = arr[i];
        arr[i] = arr[start];
        arr[end] = temp;

        quickSort(arr, i, start -1);
        quickSort(arr, start +1, j);
    }
}
