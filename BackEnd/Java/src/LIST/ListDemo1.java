package LIST;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.Consumer;

public class ListDemo1 {
    public static void main(String[] args) {
         

        // void add(int index, E element)
        List<String> l = new ArrayList<>();
        l.add("aaa");
        l.add("bbb");
        l.add("ccc");

        l.add(2,"zzz");
        System.out.println(l);
        // E remove(int index)
        String remove = l.remove(2);
        System.out.println(remove);
        System.out.println(l);
        // E set(int index, E element)
        l.set(0, "zzz");
        System.out.println(l);
        // E get(int index)
        String last = l.get(l.size() -1);
        System.out.println(last);
        System.out.println(l);

        // 5 of List for loop
        List<String>l1 = new ArrayList<>();
        l1.add("aaa");
        l1.add("bbb");
        l1.add("ccc");
        // 迭代器 loop
        Iterator<String> it = l1.iterator();
        while (it.hasNext()) {
            String str = it.next();
            System.out.println("迭代器 loop: " + str);
        }
        // ** 列表迭代器 loop
        ListIterator<String> it1 = l1.listIterator();
        while (it1.hasNext()) {
            String str = it1.next();
            if("ccc".equals(str)){
                it1.add("yyy");
            }
        }
        System.out.println("列表迭代器 loop :" + l1);
        // 增強 for loop
        for (String s : l1) {
           System.out.println("增強 for loop :" + s);
        }
        // Lambda表達式 loop
        l1.forEach( s -> System.out.println("Lambda表達式 loop :" + s));
        // for loop
        for (int i = 0; i < l1.size(); i++) {
            System.out.println("for loop :" + l1.get(i));
        }
    }
}
