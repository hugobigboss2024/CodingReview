package LIST;

import java.util.List;

public class ImmutableDemo1 {
    public static void main(String[] args) {
        // 不可變集合
        // List.of Set.of Map.of
        List<String> list = List.of("aaa","bbb","ccc","ddd");

        for(String s : list){
            System.out.println(s);
        }
        /* 
        list.remove("aaa");
        Exception in thread "main" java.lang.UnsupportedOperationException
        at java.base/java.util.ImmutableCollections.uoe(ImmutableCollections.java:142)
        at java.base/java.util.ImmutableCollections$AbstractImmutableCollection.remove(ImmutableCollections.java:150)
        at LIST.ImmutableDemo1.main(ImmutableDemo1.java:15)
        */
    }
}
