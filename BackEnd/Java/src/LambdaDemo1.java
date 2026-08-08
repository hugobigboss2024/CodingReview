import java.util.Arrays;
import java.util.Comparator;

public class LambdaDemo1 {
    public static void main(String[] args) {
        // lambda表達式(函數式編程思想的體現)
/*
函數式編程(functional programming),忽略面向對象的复習語法,強調做什麼而不是誰去做
() -> {}
 * () 對應著方法的形参
 * -> 固定格式
 * {} 對應方法的方法體
注意點:
 * Lambda表達式可以用來簡化匿名類部類的書寫 "作用"
 * Lambda表達式只能簡化函數式接口的匿名類部類寫法 "使用前提"
 * 函數式接口(只有一個抽象方法的接口叫做函數式接口,接口上方可以加上@FunctionalInterface注解)
*/
        Integer[] arr = {2,3,1,5,6,7,8,4,9};

        Arrays.sort(arr, (Integer o1, Integer o2)->{
                return o1 - o2;
            }
        );
        System.out.println(Arrays.toString(arr));
    }
}
