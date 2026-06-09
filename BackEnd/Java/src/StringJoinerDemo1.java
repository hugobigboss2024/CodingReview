import java.util.StringJoiner;

public class StringJoinerDemo1 {
    public static void main(String[] args) {
        
        StringJoiner sj = new StringJoiner("---");

        // StringJoiner的add只可以放String
        sj.add("aaa").add("bbb").add("ccc");
        System.out.println(sj);

        StringJoiner sj1 = new StringJoiner(",", "[", "]");
        sj1.add("aaa").add("bbb").add("ccc");
        System.out.println(sj1);

        System.out.println(sj1.length());

        String str = sj.toString();

    }
}
