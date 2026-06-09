package LIST;

import java.util.ArrayList;

public class ArrayListDemo1 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("aaa");
        list.add("bbb");
        list.add("ccc");
        list.add("ddd");

        System.out.println(list);

        list.remove("ddd");
        list.remove(2);

        System.out.println(list);

        list.set(1, "abc");

        System.out.println(list);

        System.out.println(list.get(0));

    }
}
