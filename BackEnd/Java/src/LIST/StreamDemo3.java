package LIST;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamDemo3 {
    public static void main(String[] args) {
        // Stream流的終結方法

        ArrayList<String> list1 = new ArrayList<>();
        Collections.addAll(list1, "roy","max","boboy","admin","may","tom","oscar","carson","mary");
        
        ArrayList<String> list2 = new ArrayList<>();
        Collections.addAll(list2, "roy-B-18","max-B-19","boboy-B-22","admin-B-21","may-G-40","tom-B-20","oscar-B-23","carson-B-25","mary-G-38");
        
        // void forEach(Consumer actiob)
        // 遍歷
        list1.stream()
        .forEach(s -> System.out.println("forEach: " + s));
        
        // long concat()
        // 統計
        long l = list1.stream().count();
        System.out.println("concat: " + l);
        
        // toArray()
        // 收集流中的數據放到數組中
        String[] arr = list1.stream().toArray(value -> new String[value]);
        Arrays.stream(arr).forEach(s -> System.out.println("toArray: " + s));
        
        // collect(Collector collector)
        // 收集流中的數據放到集合中(List/Set/Map)
        List<String> boyList = list2.stream()
        .filter(s -> "B".equals(s.split("-")[1])).collect(Collectors.toList());
        System.out.println("collect to List: " + boyList);

        Set<String> boySet = list2.stream()
        .filter(s -> "B".equals(s.split("-")[1])).collect(Collectors.toSet());
        System.out.println("collect to Set: " + boySet);
        
        Map<String, Integer> boyMap = list2.stream()
        .filter(s -> "B".equals(s.split("-")[1]))
        .collect(Collectors.toMap(s -> s.split("-")[0], s -> Integer.parseInt(s.split("-")[2])));
        System.out.println("collect to Map: " + boyMap);
    }

    public boolean stringJudge(String s){
        return s.startsWith("m") && s.length() == 3;
    }
}
