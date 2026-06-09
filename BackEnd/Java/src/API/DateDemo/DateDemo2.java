package API.DateDemo;

import java.util.*;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;

public class DateDemo2 {
    public static void main(String[] args) {
        // JDK8
        /*
        Date |
             - ZoneId 時區
             - Instant 時間軸
             - ZoneDateTime 帶時區的時間
        SimpleDateFormat |
                         - DateTimeFormatter 用於時間格式化和解析
        Calendar |
                 - LocalDate 年,月,日
                 - LocalTime 時,分,秒
                 - LocalFateTime 年,月,日  時,分,秒
        "method" |
                 - Duration 時間間隔(秒,納秒)
                 - Period 年,月,日
                 - ChronoUnit 時間間隔(所有單位)
        */
        // static Set<String> getAvailableZoneIds()
        Set<String> zoneId = ZoneId.getAvailableZoneIds();
        System.out.println(zoneId);
        System.out.println(zoneId.size());
        // static ZoneId systemDefault()
        ZoneId z = ZoneId.systemDefault();
        System.out.println(z);
        // static ZoneId of(String zoneId)
        ZoneId z1 = ZoneId.of("America/Merida");
        System.out.println(z1);

        // * Instant method
        // static Instant now()
        Instant now = Instant.now();
        System.out.println(now);
        // static Instant ofXxxx(long epochMilli)
        Instant i1 = Instant.ofEpochMilli(1L);
        Instant i2 = Instant.ofEpochSecond(2L);
        Instant i3 = Instant.ofEpochSecond(10L, 1000000000000L);
        System.out.println(i1);
        System.out.println(i2);
        System.out.println(i3);
        // ZoneDateTime atZone(ZoneId zone)
        ZonedDateTime zdt = Instant.now().atZone(ZoneId.of("Asia/Hong_Kong"));
        System.out.println(zdt);
        // boolean isXxx(Instant otherInstant)
        System.out.println(i1.isAfter(i2));
        System.out.println(i1.isBefore(i2));
        // Instant minusXxx(long millisToSubtract)
        Instant i4 = Instant.ofEpochMilli(3000L);
        Instant i5 = i4.minusSeconds(1L);
        System.out.println(i4 + ", " + i5);
        // Instant plusXxx(long millisToSubtract)
        Instant i6 = i4.plusMillis(10L);
        System.out.println(i6);

        // * ZoneDateTime
        // static ZoneDateTime now()
        ZonedDateTime now1 = ZonedDateTime.now();
        System.out.println("now1: " + now1);
        // static ZoneDateTime ofXxxx(... )
        ZonedDateTime time = ZonedDateTime.of(2025,8,30,11,11,11,0,ZoneId.of("Asia/Hong_Kong"));
        System.out.println("time: " + time);
        // ZoneDateTime withXxx(時間)
        Instant i7 = Instant.ofEpochMilli(0L);
        ZoneId z2 = ZoneId.of("Asia/Hong_Kong");
        ZonedDateTime time2 = ZonedDateTime.ofInstant(i7, z2);
        System.out.println("time2: " + time2);
        ZonedDateTime time3 = time2.withYear(2010);
        System.out.println("time3: " + time3);
        // ZoneDateTime minusXxx(時間)
        ZonedDateTime time4 = time3.minusYears(1);
        System.out.println("time4: " + time4);
        // ZoneDateTime plusXxx(時間)
        ZonedDateTime time5 = time4.plusYears(1);
        System.out.println("time5: " + time5);

        // * Calendar
        // LocalDate, LoclTime, LocalDateTime
        LocalDate nowDate = LocalDate.now();
        System.out.println("nowDate: " + nowDate);
        LocalDate ldDate = LocalDate.of(2025, 9, 1);
        System.out.println("ldDate: " +ldDate);
        int year = ldDate.getYear();
        Month m = ldDate.getMonth();
        System.out.println("year: " + year);
        System.out.println("m: " + m);
        System.out.println("m.getValue: " +m.getValue());

        LocalTime nowTime = LocalTime.now();
        int hour = nowTime.getHour();
        int minute = nowTime.getMinute();
        int second = nowTime.getSecond();
        int nano = nowTime.getNano();
        System.out.println("hour: " + hour +"minute: " + minute + "second: " + second + "nano: " + nano);

        LocalDateTime nowDateTime = LocalDateTime.now();
        System.out.println("today is: " + nowDateTime);
        System.out.println("year: " + nowDateTime.getYear());
        System.out.println("month: " + nowDateTime.getMonthValue());
        System.out.println("day: " + nowDateTime.getDayOfMonth());
        System.out.println("時: " + nowDateTime.getHour() + "分: " + nowDateTime.getMinute() + "秒: " + nowDateTime.getSecond());
        System.out.println("week: " + nowDateTime.getDayOfWeek());
        System.out.println("week: " + nowDateTime.getDayOfWeek().getValue());
        System.out.println("month: " + nowDateTime.getMonth());
        System.out.println("month: " + nowDateTime.getMonth().getValue());
        // LocalDate toLocalDate()
        LocalDate tld = nowDateTime.toLocalDate();
        System.out.println("toLocalDate: " + tld);
        // LocalDate toLocalTime()
        LocalTime tlt = nowDateTime.toLocalTime();
        System.out.println("toLocalTime: " + tlt);
        // static XXX now()
        // static XXX of(... )
        // get ...
        // isBefore, isAfter
        // with ...
        // minus ...
        // plus ...

        // * 工具類
        // Duration 
        LocalDateTime bdt1 = LocalDateTime.of(2026, 6, 8,0,0,0);
        LocalDateTime bdt2 = LocalDateTime.of(1998, 8, 31,1,59,0);
        Duration duration = Duration.between(bdt2, bdt1);
        System.out.println("相差日數: " + duration.toDays());
        System.out.println("相差時數: " + duration.toHours());
        System.out.println("相差分鍾: " + duration.toMinutes());
        System.out.println("相差秒數: " + duration.toMillis());
        // Period 
        LocalDate bd1 = LocalDate.of(2026, 6, 8);
        LocalDate bd2 = LocalDate.of(1998, 8, 31);
        Period period = Period.between(bd2, bd1);
        System.out.println("period" + period);
        System.out.println("year: " + period.getYears() + "month: " + period.getMonths() + "day: " + period.getDays());
        System.out.println("total months: " + period.toTotalMonths());
        // ChronoUnit 
        System.out.println("相差年數: " + ChronoUnit.YEARS.between(bdt2, bdt1));
        System.out.println("相差月數: " + ChronoUnit.MONTHS.between(bdt2, bdt1));
        System.out.println("相差週鍾: " + ChronoUnit.WEEKS.between(bdt2, bdt1));
        System.out.println("相差天數: " + ChronoUnit.DAYS.between(bdt2, bdt1));
        System.out.println("相差時數: " + ChronoUnit.HOURS.between(bdt2, bdt1));
        System.out.println("相差分鍾數: " + ChronoUnit.MINUTES.between(bdt2, bdt1));
        System.out.println("相差秒數: " + ChronoUnit.SECONDS.between(bdt2, bdt1));
        System.out.println("相差毫秒數: " + ChronoUnit.MILLIS.between(bdt2, bdt1));
        System.out.println("相差微秒數: " + ChronoUnit.MICROS.between(bdt2, bdt1));
        System.out.println("相差納秒數: " + ChronoUnit.NANOS.between(bdt2, bdt1));
        System.out.println("相差半天數: " + ChronoUnit.HALF_DAYS.between(bdt2, bdt1));
        System.out.println("相差的十年數: " + ChronoUnit.DECADES.between(bdt2, bdt1));
        System.out.println("相差的世紀: " + ChronoUnit.CENTURIES.between(bdt2, bdt1));
        System.out.println("相差千年數: " + ChronoUnit.MILLENNIA.between(bdt2, bdt1));
        System.out.println("相差紀元鍾: " + ChronoUnit.ERAS.between(bdt2, bdt1));
    }
}
