package API.RegexDemo;

public class RegexDemo1 {
    public static void main(String[] args) {
        
        String qq = "1234567890";
        System.out.println(check(qq));
        // matches和自己寫的xheck得出相同功能
        System.out.println(qq.matches("[1-9]\\d{5,19}"));
/*
[abc] 符合 a、b、c 中的任一個
[^abc] 符合除了 a、b、c 之外的任一個字符
[q-zA-Z] 符合小寫 q 到 z，或大寫 A 到 Z
[a-d[m-p]] 符合 a、b、c、d 或 m 到 p
[a-z&&[def]] 匹配交集：a-z 和 def
[a-z&&[^bc]] 匹配a-z 減掉 b、c
[a-z&&[^m-p]] 匹配a-z 減掉 m、n、o、p
. 匹配“任意單一字符”
\d 符合數字：0~`9`
\D 匹配非數字
\s 符合空白字元：空格、Tab、換行、回車等
\S 匹配非空白字符
\w 符合單字字符：[a-zA-Z0-9_]
\W 匹配非單詞字符
X?：出現 0 或 1 次
X*：出現 0 次或多次X+：出現 1 次或多次
X{n}：剛好出現 n 次
X{n,}：至少出現 n 次
X{n,m}：出現至少 n 次、最多 m 次
*/
        // 
    }

    public static boolean check(String s){
        // 6-20位數字,不可以是0開頭
        int len = s.length();
        if(len < 6 || len > 20){
            return false;
        }
        if(s.startsWith("0")){
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if(c < '0' || c > '9'){
                return false;
            }
        }
        return true;
    }
}

