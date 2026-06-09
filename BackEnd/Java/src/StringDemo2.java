public class StringDemo2 {
    public static void main(String[] args) {
        // 直接賦值建立字串對象
        String s1 = "qwertyuiosdfg";
        System.out.println("s1 = " + s1);
        // 透過new關鍵字建立空白字串對象
        String s2 = new String();
        System.out.println("s2 = " + s2);
        
        String s3 = new String("qwertyuiosdfg");
        System.out.println("s3 = " + s3);

        // 修改字串物件中的字串內容
        char[] chs = {'q', 'w', 'e', 'r', 't', 'y'};
        String s4 = new String(chs);
        System.out.println("s4 = " + s4);

        // 通過位元組數組創建字串對象
        byte[] bytes = {97, 98, 99, 100, 101};
        String s5 = new String(bytes);
        System.out.println("s5 = " + s5);
        
        /*
        StringTable 字串常數池：
        當我們直接賦值一個字串時，JVM會在字串常數池中查找是否已經存在相同內容的字串對象，如果存在，則直接引用該對象；如果不存在，則創建一個新的字串對象並放入常數池中。這種方式可以節省記憶體空間，因為相同內容的字串只會存在一個物件。        
        */
    }
}
