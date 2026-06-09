package API.BigIntegerDemo;

import java.math.BigInteger;
import java.util.Random;

public class BigIntegerDemo1 {
    public static void main(String[] args) {
        // (int num, Ramdom rnd)獲取隨機大整數, 0~2的num次方-1
        BigInteger bd1 = new BigInteger(4, new Random());
        System.out.println(bd1); // 4[0~15]
        // (String val)獲取指定的大整數
        BigInteger bd2 = new BigInteger("100");
        System.out.println(bd2);
        // (String val, int radix)獲取指定進制的大整數
        BigInteger bd3 = new BigInteger("100", 10);
        System.out.println(bd3);
        // valueOf(long val)
        BigInteger bd4 = BigInteger.valueOf(100);
        int a = 99;
        BigInteger bd5 = BigInteger.valueOf(a);
        System.out.println(bd4 + ", " + bd5);
        // BigInteger.valueOf()中-16到16不會創建新對像
    }
}
