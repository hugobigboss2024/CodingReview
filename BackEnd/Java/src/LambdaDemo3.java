import java.util.Arrays;
import java.util.Comparator;

import Interface.Demo2.Inter;

public class LambdaDemo3 {
    public static void main(String[] args) {
        
        Integer[] arr = {2,3,1,5,6,7,8,4,9};

        /*
        Arrays.sort(arr, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2){
                return o1 - o2;
            }
        });
        */
       Arrays.sort(arr, (o1, o2)-> o2 - o1);

       System.out.println(Arrays.toString(arr));

       String[] arr1 = {"a","aaaa","aaa","aa"};
       Arrays.sort(arr1, (o1, o2) -> o1.length() - o2.length());
       System.out.println(Arrays.toString(arr1));
    }
}
