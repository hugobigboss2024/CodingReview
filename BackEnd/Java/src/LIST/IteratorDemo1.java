package LIST;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class IteratorDemo1 {
    public static void main(String[] args) {
        // 
        Collection<String> coll = new ArrayList<>();
        coll.add("andy");
        coll.add("boby");
        coll.add("carson");
        coll.add("daniel");
        //迭代器遍歷
        // 集合獲取迭代器 Iterator<E> iterator();
        Iterator<String> it = coll.iterator();
        // boolean hasNext()
        while (it.hasNext()) {
        // E next()
            String str = it.next();
            if("boby".equals(str)){
                it.remove();
            }
            System.out.println(str);
        }
        System.out.println(coll);
        // 增強for遍歷
        Collection<String> coll1 = new ArrayList<>();
        coll1.add("andy");
        coll1.add("boby");
        coll1.add("carson");
        coll1.add("daniel");
        for(String s : coll1){
            System.out.println(s);
        }
        // Lambda表達式遍歷
        // forEach
        coll1.forEach(s -> System.out.println(s));

    }
}
