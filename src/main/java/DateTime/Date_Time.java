package DateTime;

import com.sun.source.util.SourcePositions;

import javax.swing.text.DateFormatter;
import java.text.DateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.regex.Pattern;

public class Date_Time {
    public static void main(String[] args) {
        //Local Time
        ZonedDateTime zn=ZonedDateTime.now();
        System.out.println(zn);

        LocalTime time = LocalTime.now();
        System.out.println(time);
        LocalTime t1=LocalTime.of(10,45,40);
        System.out.println(t1);
        System.out.println(time.getMinute());
        System.out.println(time.getHour());
        System.out.println(time.minusHours(2));
        System.out.println(time.plusHours(2));
        System.out.println(time.format(DateTimeFormatter.ISO_LOCAL_TIME));

       // Date
        LocalDate date = LocalDate.now();
        System.out.println(date);
        //Specific date Time
        LocalDate date1 = LocalDate.of(2001,8,30);
        System.out.println(date1.getDayOfMonth());
        System.out.println(date1);
        System.out.println(date.plusDays(2));
        System.out.println(date.minusDays(2));
        System.out.println(date.atTime(LocalTime.ofSecondOfDay(5)));
        System.out.println(date.getMonth());
        System.out.println(date.getDayOfMonth());
        System.out.println(date.getYear());
        System.out.println(date.getDayOfYear());
        System.out.println(date.plusWeeks(2));
        System.out.println(date.getDayOfWeek());

       //Local Date Time
        //Adding days
        LocalDateTime localDateTime = LocalDateTime.of(2024,9,13,11,42);
        localDateTime = localDateTime.plusDays(2);
        localDateTime = localDateTime.minusDays(2);
        localDateTime = localDateTime.minusHours(2);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-mm-yy");
//      System.out.println(LocalDateTime.format(formatter);
        System.out.println(LocalDateTime.now());
        System.out.println(localDateTime.plusDays(10));


        LocalDateTime ldt=LocalDateTime.now();
        DateTimeFormatter df=DateTimeFormatter.ofPattern("dd/MM/yyyy E a");
        String mydate= ldt.format(df);
        System.out.println(mydate);
        LocalTime time12=LocalTime.now(ZoneId.of("GMT"));
        System.out.println(time12);

        System.out.println(ldt.plusDays(10) + " ");
//        for(String zone : ZoneId.getAvailableZoneIds()) {
//            System.out.println(zone);
//        }
    }

}
