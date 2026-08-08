package LIST;

import java.util.LinkedHashMap;

public class LinkedHashMapdemo {
    public static void main(String[] args) {
        // LinkedHashMap
        LinkedHashMap<String,Integer> lhm = new LinkedHashMap<>();
        lhm.put("a", 123);
        lhm.put("a", 123);
        lhm.put("a", 100);
        lhm.put("b", 98);
        lhm.put("z", 80);
        lhm.put("c", 70);

        System.out.println(lhm);

    }
}
