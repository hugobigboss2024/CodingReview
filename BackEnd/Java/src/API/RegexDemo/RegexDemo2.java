package API.RegexDemo;

public class RegexDemo2 {
    public static void main(String[] args) {
        // 1開頭,第二位數3到9,共9個數字
        String regex1 = "1[3-9]\\d{9}";
        System.out.println("13632172261".matches(regex1));
        System.out.println("13996537342".matches(regex1));
        System.out.println("13112345678".matches(regex1));
        // 0開頭,可以出現一次或不出現 - ,長度5-10
        String regex2 = "0\\d{2,3}-?[1-9]\\d{4,9}";
        System.out.println("020-2324242".matches(regex2));
        System.out.println("02122442".matches(regex2));
        System.out.println("0712-3242434".matches(regex2));
        // 英文字或數字和_ ,一個@,
        String regex3 = "\\w+@[\\w&&[^_]]{2,7}(\\.[a-zA-Z]{2,3}){1,2}";
        System.out.println("abc12_3@gmail.com".matches(regex3));
        System.out.println("outlook@outlook.com".matches(regex3));
        System.out.println("123hk@yahoo.com.hk".matches(regex3));
        // 24小時
        String regex4 = "([01]\\d|2[0-3]):[0-5]\\d:[0-5]\\d";
        System.out.println("23:23:23".matches(regex4));
        // user name
        String regex5 = "\\w{4,16}";
        String userName = "bigbiss2021";
        String userName1 = "Sai_Ber";
        String userName2 = "thp-hacker";
        System.out.println(userName.matches(regex5));
        System.out.println(userName1.matches(regex5));
        System.out.println(userName2.matches(regex5));
        // ID card number
        String regex6 = "[A-Z]\\d{7}";
        String id1 = "X4886494";
        String id2 = "C98765432";
        String id3 = "m0000000";
        System.out.println(id1.matches(regex6));
        System.out.println(id2.matches(regex6));
        System.out.println(id3.matches(regex6));
    }
}
