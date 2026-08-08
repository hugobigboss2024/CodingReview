package Generics;

import java.util.ArrayList;

public class GenericsDemo1 {
    public static void main(String[] args) {
        // Generics class
        myArratList<String> l = new myArratList<>();
        l.add("aaa");
        l.add("bbb");
        l.add("ccc");

        System.out.println(l);

        myArratList<Integer> l1 = new myArratList<>();
        l1.add(1);
        l1.add(2);
        l1.add(3);

        System.out.println(l1);
        System.out.println(l1.get(0));

        ArrayList<String> l2 = new ArrayList<>();
        ListUtil.addAll(l2, "aaa", "bbb", "ccc", "ddd");
        System.out.println(l2);

        myArrayList2 l3 = new myArrayList2();
        l3.add("aaa");
        /*
        泛型的通配符 
        ? extends E
        表示可以傳遞E或者E的E所有的子類賣型
        ? super E
        表示可以傳遞E或者E所有的父類類型
        */
    }
    public static void method(ArrayList<? super Ye> list){

    }
}
class Ye{

}
class Fu extends Ye{

}
class Zi extends Fu{
    
}