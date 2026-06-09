package API.DateDemo;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateDemo1 {
    public static void main(String[] args) throws ParseException {
        // JDK7 前
        // Date
        Date d = new Date();
        // SimpleDateFormat
        // final String format(Date date)
        SimpleDateFormat sdf = new SimpleDateFormat();
        String str = sdf.format(d);
        System.out.println(str);
        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy年mm月dd日 HH:mm:ss");
        String str1 = sdf1.format(d);
        System.out.println(str1);
        SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy年mm月dd日 HH:mm:ss EE");
        String str2 = sdf2.format(d);
        System.out.println(str2);
        // Date parse(String source)
        String str3 = "2023-11-11 11:11:11";
        SimpleDateFormat sdf3 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date d1 = sdf3.parse(str3);
        System.out.println(d1.getTime());
        System.out.println(sdf3.format(d1));

        String str4 = "2000-11-11";
        SimpleDateFormat sdf4 = new SimpleDateFormat("yyyy-MM-dd");
        Date d2 = sdf4.parse(str4);
        SimpleDateFormat sdf5 = new SimpleDateFormat("yyyy年MM月dd日");
        String str5 = sdf5.format(d2);
        System.out.println(str5);

        
    }
}
