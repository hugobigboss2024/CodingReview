package Algorithm;

import java.util.ArrayList;

public class BasicSearch {
    public static void main(String[] args) {
        // 基本查找(順序查找)

        // 查找一個元素是否存在
        int[] arr = {7,131,127,147,81,103,23,7,79};
        System.out.println(isItHave(arr, 0));
        System.out.println(isItHave(arr, 55));
        System.out.println(isItHave(arr, 23));

        // 查找某元素在數組中索引(不考慮是否重複)
        System.out.println(numberOf(arr, 79));
        System.out.println(numberOf(arr, 99));
        System.out.println(numberOf(arr, 101));

        // 查找某元素在數組中索引(慮是否重複)
        ArrayList<Integer> list = searchNumbers(arr, 7);
        System.out.println(list.toString());

    }
    // 查找一個元素是否存在的方法
    public static boolean isItHave(int[] arr, int num){
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == num){
                return true;
            }
        }
        return false;
    }
    // 查找某元素在數組中索引的方法(不考慮是否重複)
    public static int numberOf(int[] arr, int num){
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == num){
                return i;
            }
        }
        return -1;
    }
    // 查找某元素在數組中索引的方法(考慮是否重複)
    public static ArrayList<Integer> searchNumbers(int[] arr, int num){
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == num){
                list.add(i);
            }
        }
        return list;
    }
}
