package LIST;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Consumer;

public class SetDemo1 {
    public static void main(String[] args) {
        // Set

        Set<String> s = new HashSet<>();

        boolean b1 = s.add("tom");
        boolean b2 = s.add("tom");

        System.out.println(b1);
        System.out.println(b2);
        System.out.println(s);

        Set<String> s1 = new HashSet<>();

        s1.add("tom");
        s1.add("peter");
        s1.add("mary");
        s1.add("lucas");

        System.out.println(s1);

        Iterator<String> it = s1.iterator();
        while (it.hasNext()) {
            String str = it.next();
            System.out.println(str);
        }

        for(String str : s1){
            System.out.println(str);
        }

        s1.forEach(str -> System.out.println(str));
    }
}
