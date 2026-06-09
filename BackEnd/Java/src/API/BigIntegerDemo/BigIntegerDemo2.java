package API.BigIntegerDemo;

import java.math.BigInteger;

public class BigIntegerDemo2 {
    public static void main(String[] args) {
        // BigInteger成員方法
        BigInteger bi1 = BigInteger.valueOf(10);
        BigInteger bi2 = BigInteger.valueOf(16);
        // BigInteger add(BigInteger val)
        BigInteger bi3 = bi1.add(bi2);
        System.out.println(bi3);
        // BigInteger subtract(BigInteger val)
        System.out.println(bi2.subtract(bi1));
        // BigInteger multiply(BigInteger val)
        System.out.println(bi1.multiply(bi2));
        // BigInteger divide(BigInteger val)
        System.out.println(bi3.divide(bi1));
        // BigInteger[] divideAndRemainder(BigInteger val)
        BigInteger[] arr = bi3.divideAndRemainder(bi1);
        System.out.println(arr.length);
        System.out.println(arr[0] + ", " + arr[1]);
        // boolean equals(Object x)
        System.out.println(bi1.equals(bi2));
        // BigInteger pow(int exponent)
        System.out.println(bi3.pow(2));
        // BigInteger max/min(BigInteger val)
        System.out.println(bi1.max(bi2));
        System.out.println(bi1.min(bi2));
        // int intValue(BigInteger val)
        int a = bi1.intValue();
        System.out.println(a);
    }
}
