package LIST;

import java.util.ArrayList;
import java.util.Collections;
import java.util.stream.Stream;

public class StreamDemo2 {
    public static void main(String[] args) {
        // Stream流的中間方法

        ArrayList<String> list1 = new ArrayList<>();
        Collections.addAll(list1, "roy","max","boboy","admin","may","tom","oscar","carson","mary");

        ArrayList<String> list2 = new ArrayList<>();
        Collections.addAll(list2, "boboy","admin","may","tom","admin","may","tom");

        ArrayList<String> list3 = new ArrayList<>();
        Collections.addAll(list3, "roy","max");

        ArrayList<String> list4 = new ArrayList<>();
        Collections.addAll(list4, "roy-18","max-19","boboy-22","admin-21","may-40","tom-20","oscar-23","carson-25","mary-38");


        // Stream<t> filter(Predicate<? super T> predicate)
        // 過濾
        list1.stream()
        .filter(s -> s.startsWith("m"))
        .forEach(s -> System.out.println("filter: " + s));
        // Stream<T> limit(long maxSize)     
        // 獲取前幾個元素
        list1.stream()
        .limit(5)
        .forEach(s -> System.out.println("limit: " + s));
        // Stream<T> skip(long n)
        // 跳過前幾個元素
        list1.stream()
        .skip(3)
        .forEach(s -> System.out.println("skip: " + s));
        // Stream<T> distinct()
        // 元素去重, 依賴(hashCode和equals方法)
        list2.stream()
        .distinct()
        .forEach(s -> System.out.println("distinct: " + s));
        // static <T> Stream<T> concat(Stream a, Stream b)
        // 合併a和b兩個流為一個流
        Stream.concat(list2.stream(), list3.stream())
        .forEach(s -> System.out.println("concat: " + s));
        // Stream<R> map(Function<T, R> mapper)
        // 轉換流中的數據類型
        list4.stream()
        .map(s -> Integer.parseInt(s.split("-")[1]))
        .forEach(s -> System.out.println("map: " + s));
    }
}
