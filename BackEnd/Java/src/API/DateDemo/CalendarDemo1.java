package API.DateDemo;

import java.time.Year;
import java.util.Calendar;
import java.util.Date;

public class CalendarDemo1 {
    public static void main(String[] args) {
        // Calendar
        
        // final Data getTime()
        Calendar c = Calendar.getInstance();
        System.out.println(c);
        // final setTime(Date date)
        Date d = new Date(0L);
        c.setTime(d);
        System.out.println(c);
        // long getTimeInMillis()
        //void setTimeInMillis(long millis)
        // int get(int field)
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);
        int week = c.get(Calendar.DAY_OF_WEEK);
        System.out.println(year + ", " + month + ", " + day + ", " + week);
        // void set(int field, int value)
        Calendar c1 = Calendar.getInstance();
        c1.set(Calendar.YEAR, 2000);
        System.out.println(c1.get(Calendar.YEAR));
        // void add(int field, int amount)
        Calendar c2 = Calendar.getInstance();
        c2.set(Calendar.YEAR, 2000);
        c2.set(Calendar.MONTH, 8);
        c2.set(Calendar.DAY_OF_MONTH, 9);
        c2.add(Calendar.MONTH, 1);
        c2.add(Calendar.YEAR, -1);
        System.out.println(c2.get(Calendar.YEAR));
        System.out.println(c2.get(Calendar.MONTH));
        System.out.println(c2.get(Calendar.DAY_OF_MONTH));
    }
}
