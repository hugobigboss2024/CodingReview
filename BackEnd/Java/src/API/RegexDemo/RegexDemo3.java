package API.RegexDemo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexDemo3 {
    public static void main(String[] args) {
        // reptile 爬蟲
        // Pattern , Matcher

        // 本地爬蟲
        String str = "Gson.jar 是 Google 開發的強大 Java 函式庫，專門用於在 Java 物件與 JSON 資料之間進行序列化與反序列化轉換。它支援泛型與複雜結構，無須在 Java 類別加上註解即可直接對映。Gson 2.10.1 到 2.11.0最低 Java 版本：Java7最高支援：完全支援 Java8、Java11、Java17 以及 Java21 等現代化版本。註：此版本也正式支援 Java16 之後推出的 Record 語法。Gson 2.12.0 或更新版本最低 Java 版本：Java8註：新版已正式放棄對舊時代 Java7 的支援。Gson 2.8.9 或更舊版本最低 Java 版本：Java6";
        String sb = "abbbbbbbbbbbbbbbbbbbbbaaaaaaaaa";
        Pattern p = Pattern.compile("Java\\d{0,2}");
        Matcher m = p.matcher(str);
        while (m.find()) {
            String s = m.group();
            System.out.println(s);
        }
        // Java(?=8|11|17)表示找java後有跟上8/11/17但只返回"Java", ?i表示不分大小寫
        Pattern p1 = Pattern.compile("((?i)Java)(?=8|11|17)");
        // 把?=改成?:表示返回"Java"和後面的數字
        Pattern p2 = Pattern.compile("((?i)Java)(?:8|11|17)");
        Matcher m1 = p2.matcher(str);
        while (m1.find()) {
            String s = m.group();
            System.out.println(s);
        }
        // 貪婪爬取(默認)
        Pattern p3 = Pattern.compile("ab+");
        Matcher m2 = p3.matcher(sb);
        while (m2.find()) {
            String s = m2.group();
            System.out.println(s);
        }

        // 非貪婪爬取(加上 ? )
        Pattern p4 = Pattern.compile("ab+?");
        Matcher m3 = p4.matcher(sb);
        while (m3.find()) {
            String s = m3.group();
            System.out.println(s);
        }
        // 網絡爬蟲
        // https://zh.wikipedia.org/wiki/%E6%95%B0%E6%8D%AE
        try {
            URL url1 = new URL("https://deskin.io/zh/download/deskin-personal");
            URLConnection conn = url1.openConnection();
            try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"))) {
                String line;
                String regex = "[w|W]{3,8}";
                Pattern pattern = Pattern.compile(regex);
                while ((line = br.readLine()) != null) {
                    System.out.println(line);
                    Matcher matcher = pattern.matcher(line);
                    while (matcher.find()) {
                        System.out.println(matcher.group());
                    }
                }
                br.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
