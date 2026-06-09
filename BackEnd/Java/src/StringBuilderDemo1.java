import java.util.Scanner;

public class StringBuilderDemo1 {
    public static void main(String[] args) {
        
        StringBuilder sb = new StringBuilder("Hello");

        sb.append(1);
        sb.append(2.3);
        sb.append(true);

        /*
        鏈式編程: 基於一個方法的結果,如果他的返回值是同一類型繼續用其他的方法
        EG : sb.append(1).append(2.3).append(true).toString();
        */

        System.out.println(sb);

        sb.reverse();

        System.out.println(sb);

        System.out.println(sb.length());

        String s = sb.toString();

        System.out.println(s);

        // int array to string
        int[] arr = {1,2,3};
        String arrToString = arrToString(arr);
        System.out.println(arrToString);

        // 對稱字符串
        Scanner sc = new Scanner(System.in);
        System.out.println("intput a string");
        String str = sc.next();

        String result = new StringBuilder(str).reverse().toString();

        if(str.equals(result)){
            System.out.println("是對稱字符串");
        }else{
            System.out.println("不是對稱字符串");
        }

    }
    public static String arrToString(int[] arr){
        StringBuilder sb = new StringBuilder();
        sb.append("[");

        for(int i =0; i < arr.length; i++){
            if(i == arr.length -1){
                sb.append(arr[i]);
            }else{
                sb.append(arr[i]).append(", ");
            }

        }
        sb.append("]");
        return sb.toString();
    }
}
