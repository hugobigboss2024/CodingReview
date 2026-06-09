public class StringDemo3 {
    public static void main(String[] args) {
        // String 比較
        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = new String("Hello");
        String s4 = new String("hello");
        // 直接比較
        System.out.println("s1 == s2: " + (s1 == s2)); // true
        System.out.println("s1 == s3: " + (s1 == s3)); // false
        System.out.println("s1 == s4: " + (s1 == s4)); // false
        // 使用equals方法比較內容
        System.out.println("s1.equals(s2): " + s1.equals(s2)); // true
        System.out.println("s1.equals(s3): " + s1.equals(s3)); // true
        System.out.println("s1.equals(s4): " + s1.equals(s4)); // false
        // 使用equalsIgnoreCase方法比較內容，忽略大小寫
        System.out.println("s1.equalsIgnoreCase(s4): " + s1.equalsIgnoreCase(s4)); // true
        /*
        ==
        基本數據類型：比較值是否相等
        引用數據類型：比較引用是否指向同一個對象,即比較內存地址是否相同
        */
    }
}
