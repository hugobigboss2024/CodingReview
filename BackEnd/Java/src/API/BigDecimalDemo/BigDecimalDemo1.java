package API.BigDecimalDemo;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class BigDecimalDemo1 {
    public static void main(String[] args) {
        
        // 用double來創建對象有可能不精確不建議使用
        BigDecimal bd1 = new BigDecimal(0.01);
        BigDecimal bd2 = new BigDecimal(0.09);
        // valueOf()
        BigDecimal bd5 = BigDecimal.valueOf(10);
        BigDecimal bd6 = BigDecimal.valueOf(999.9);
        System.out.println(bd5 + ", " + bd6);
        
        System.out.println(bd1 + ", " + bd2);
        // 用String比較好
        BigDecimal bd3 = new BigDecimal("0.01");
        BigDecimal bd4 = new BigDecimal("0.09");
        System.out.println(bd3 + ", " + bd4);
        // add
        System.out.println(bd3.add(bd4));
        // subtract
        System.out.println(bd1.subtract(bd2));
        // multiply
        System.out.println(bd1.multiply(bd2));
        // divide
        System.out.println(bd5.divide(BigDecimal.valueOf(2)));
        System.out.println(bd1.divide(bd2, 9, RoundingMode.HALF_UP));

    }
}
