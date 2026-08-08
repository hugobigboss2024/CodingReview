package LIST;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.stream.Stream;

public class StreamDemo1 {
    public static void main(String[] args) {
        // Stream

        ArrayList<String> list = new ArrayList<>();

        list.add("tom");
        list.add("tommy");
        list.add("leo");
        list.add("tim");
        list.add("ten");

        list.stream().filter(name -> name.startsWith("t")).filter(name -> name.length() == 3).forEach(name -> System.out.println(name));

        //單列集合 default Stream<E> stream() // Collection中默認方法
        ArrayList<String> list1 = new ArrayList<>();
        Collections.addAll(list1, "a","b","c","d","e");
        list1.stream().forEach(s -> System.out.print(s));

        //雙列集合  // 無法直接使用stream流 
        HashMap<String,Integer> hm = new HashMap<>();
        hm.put("aaa", 111);
        hm.put("bbb", 222);
        hm.put("ccc", 333);
        hm.put("ddd", 444);

        hm.keySet().stream().forEach(s -> System.out.println(s));

        hm.entrySet().stream().forEach(s -> System.out.println(s));

        //數組 public static <T> Stream <T> stream(T[] array) // Arrays工具類中的靜態方法
        int[] arr = {1,2,3,4,5,6,7,8,9,10};

        Arrays.stream(arr).forEach(s -> System.out.println(s));
        //一堆零散數據 public static <T> Stream <T> of(T values) // Stream接口中的靜態方法
        Stream.of("1","2","3","4","5").forEach(s -> System.out.println(s));
    }
}
