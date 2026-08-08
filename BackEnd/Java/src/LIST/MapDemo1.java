package LIST;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;

public class MapDemo1 {
    public static void main(String[] args) {
        // Map

        Map<String,String> m = new HashMap<>();

        // Map method
        // V put(K key, V value) 添加元素
        m.put("tom", "mary");
        m.put("leo", "may");
        m.put("oscar", "kelly");
        String values = m.put("tom", "mandy");
        System.out.println(values);
        System.out.println(m);
        // V remove(Object key) 根據鍵刪除鍵值對元素
        String result = m.remove("leo");
        System.out.println(result);
        // void clear() 刪除所有鍵值對元素
        // m.clear();
        // boolean containsKey(Object key) 判決集合是否包含指定的鍵
        System.out.println("containsKey: " + m.containsKey("tom"));
        // boolean containsValue(Object value) 判決集合是否包含指定的值
        System.out.println("containsValue: " + m.containsValue("mandy"));
        // boolean isEmpty() 判決集合是否為空
        System.out.println("isEmpty: " + m.isEmpty());
        // int size() 集合長度,鍵值對的個數
        System.out.println("size: " + m.size());

        // Map遍歷
        // 鍵找值
        Set<String> keys = m.keySet();
        for(String key : keys){
            String value = m.get(key);
            System.out.println("鍵找值: " + key + " = " + value);
        }
        // 鍵值對
        Set<Map.Entry<String,String>> entries = m.entrySet();
        for(Map.Entry<String,String> entry : entries){
            String key = entry.getKey();
            String val = entry.getValue();
            System.out.println("鍵值對: " + key + " = " + val);
        }
        // Lambda表達式
        // new BiConsumer<K,V>()
        // Override accept(K,V)
        m.forEach((key, vals) -> System.out.println("Lambda表達式: " + key + " = " + vals));
    }
}
