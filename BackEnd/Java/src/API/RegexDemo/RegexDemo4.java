package API.RegexDemo;

public class RegexDemo4 {
    public static void main(String[] args) {
        // string replaceAll(String regex, String newStr)替換
        String s1 = "哈哈哈xfcgvhj765嗨_嗨jhg345iuy";
        //把中文和_之外的字替換成AA
        String result1 = s1.replaceAll("[\\w&&[^_]]+", "AA");
        System.out.println(result1);

        // String[] sploit(String regex)切割
        // 把頭三個字替換成AA切割出來
        String s2 = "哈哈哈xfcgvhj765嗨_嗨jhg345iuy唷唷";
        String[] arr = s2.split("[\\w&&[^_]]+");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

    }
}
