import java.util.Scanner;
public class StringTraversing {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("input a string");
        String str = sc.next();

        for(int i = 0; i < str.length(); i++){
            // charAt
            char c = str.charAt(i);
            System.out.println(c);
        }

        int bigCount = 0;
        int smallCount = 0;
        int numberCount = 0;
        for(int i = 0; i < str.length(); i++){
            char c = str.charAt(i);
            if(c >= 'a' && c <= 'z'){
                smallCount++;
            }else if(c >= 'A' && c <= 'z'){
                bigCount++;
            }else if(c >= '0' && c <= '9'){
                numberCount++;
            }
        }
        System.out.println("smallCount: " + smallCount);
        System.out.println("bigCount: " + bigCount);
        System.out.println("numberCount: " + numberCount);

        //int arry to string
        int[] arr = {1,2,3};
        String as = arrToString(arr);
        System.out.println(as);

        // reverser string
        String reverser = reverser(as);
        System.out.println(reverser);
    }

    public static String arrToString(int[] arr){
        if(arr == null){
            return "";
        }
        if(arr.length == 0){
            return "[]";
        }
        String result = "[";
        for(int i = 0; i < arr.length; i++){
            if(i == arr.length -1){
            result = result + arr[i];
            }else{
            result = result + arr[i] + ",";
            }
        }
        result = result + "]";
        return result;

    }

    public static String reverser(String s){
        String result = "";
        for(int i = s.length() -1; i >= 0; i--){
            char c = s.charAt(i);
            result = result + c;
        }
        return result; 

    }
}
