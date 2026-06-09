package API.PackageClassDemo;

public class IntegerDemo1 {
    public static void main(String[] args) {
        // byte Byte
        // shot Shot
        // char Character *
        // int Integer *
        // long Long
        // float Float
        // double Double
        // boolean Boolean
        
        // JDK >= 5
        Integer i = 10;
        Integer i1 = 10;
        int i2 = i1;
        Integer i3 = i + i1;

        // static String toBinaryString(int i)
        Integer i4 = 127;
        String binary = Integer.toBinaryString(i4);
        System.out.println("binary: " + binary);
        // static String toOctalString(int i)
        String octal = Integer.toOctalString(i4);
        System.out.println("oxtal: " + octal);
        // static String toHexString(int i)
        String hex = Integer.toHexString(i4);
        System.out.println("hex: " + hex);
        // static int parseInt(String s)
        String s = "2";
        System.out.println(Integer.parseInt("128") + Integer.parseInt(s) + 1);

    }
}
