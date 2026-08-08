package API.ArraysDemo;

import java.util.Arrays;
import java.util.Comparator;

public class ArraysDemo1 {
    public static void main(String[] args) {
        
        // start string toString(數組)
        // 把數組拼接成一個字符
        int[] arr = {1,2,3,4,5,6,7};
        System.out.println("toString: " + Arrays.toString(arr));
        // static int binarySearch(數組, 查找的元素)
        // 二分法查找元素
        System.out.println("binarySearch: " + Arrays.binarySearch(arr, 6));
        System.out.println("binarySearch: " + Arrays.binarySearch(arr, 2));
        System.out.println("binarySearch: " + Arrays.binarySearch(arr, 20));
        // static int[] copyOf(原數組, 新數組的長度)
        // copy數組
        int[] arr2 = Arrays.copyOf(arr, 12);
        System.out.println("copyOf: " + Arrays.toString(arr2));
        // static int[] copyOfRange(原數組, 起始索引, 結束索引)
        // 指定範圍copy數組
        int[] arr3 = Arrays.copyOfRange(arr, 0, 4);
        System.out.println("copyOfRange: " + Arrays.toString(arr3));
        // static void fill(數組, 原素)
        // 填充數組
        Arrays.fill(arr, 99);
        System.out.println("fill: " + Arrays.toString(arr));
        // static void sort(數組)
        // 按照默認方式進行數組排序
        int[] arr4 = {10,2,3,5,6,1,7,8,4,9};
        Arrays.sort(arr4);
        System.out.println("sort: " + Arrays.toString(arr4));
        // static void sort(包裝類數組, 排列規則)
        // 按照指定的規則排序
        Integer[] arr5 = {10,2,3,5,6,1,7,8,4,9};
        Arrays.sort(arr5, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2){
                return o1 - o2;
            }
        });
        System.out.println(Arrays.toString(arr5));
    }
}
