package exam;

import java.util.Scanner;

public class TwoTypesOfRomanNumerals {
    public static void main(String[] args) {
        // 輸入一個字符串
        // 長度小於或等於9
        // 只能是數字
        // 對比轉換: 
        // I-1 , II-2 , III-3 , IV-4 , V-5 , VI-6 , VII-7 , VIII-8 , IX-9
        // 羅馬數字沒有0, 0可轉做 " "

        Scanner sc = new Scanner(System.in);
        String str;
        while (true) {
            System.out.println("input");
            str = sc.next();

            boolean flag = checkStr(str);
            if(flag){
                break;                
            }else{
                System.out.println("error");
                continue;
            }
        }

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < str.length(); i++){
            char c = str.charAt(i);
            int number = c - '0'; // 48
            String s = changeLuoMa(number);
            sb.append(s);
        }
        System.out.println(sb);


    }

    public static String changeLuoMa(int number){
        String[] arr = {" "," I"," II"," III"," IV"," V"," VI"," VII"," VIII"," IX"};
        return arr[number];
    }

    public static String changeLuoMa2(char number){
        String str;
        switch (number) {
            case '0' -> str = "";
            case '1' -> str = "I";
            case '2' -> str = "II";
            case '3' -> str = "III";
            case '4' -> str = "IV";
            case '5' -> str = "V";
            case '6' -> str = "VI";
            case '7' -> str = "VII";
            case '8' -> str = "VIII";
            case '9' -> str = "IX";
            default -> str = "";
                
        }
        return str;
    }

    public static boolean checkStr(String str){

        if(str.length() > 9){
            return false;
        }

        for(int i = 0; i < str.length(); i++){
            char c = str.charAt(i);
            if(c < '0' || c > '9'){
                return false;
            }
        }
        return true;
    }
}
