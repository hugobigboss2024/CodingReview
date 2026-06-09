package exam;

public class AdjustTheString {
    
    public static void main(String[] args) {
        
        String strA = "abcde";
        String strB = "cdeab";

        boolean flag = check(strA, strB);

        System.out.println(flag);
        
        

    }
    public static String rotate2(String str){
        char[] c = str.toCharArray();
        char first = c[0];
        for(int i = 1; i < c.length; i++){
            c[i -1] = c[i];
        }
        c[c.length - 1] = first;

        String result = new String(c);
        return result;
    }
    
    public static String rotate(String str){
        char first = str.charAt(0);
        String end = str.substring(1);
        return end + first;

    }

    public static boolean check(String strA, String strB){
        for(int i = 0; i < strA.length(); i++){
            strA = rotate(strA);
            if(strA.equals(strB)){
                return true;
            }

        }
        return false;

    }
}
