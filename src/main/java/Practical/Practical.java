package Practical;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

class Janavi {
    static String company = "EPAM";
    
    static void show() {
        System.out.println("Hello");
    }
    
    public static void main(String[] args) {
        Janavi.show();
        System.out.println(Janavi.company);

        String s1="ABC";
        String s2="ABC";

        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());
        // print results of equality/hashCode comparison
        System.out.println(s1.equals(s2));
        System.out.println(s1.hashCode() == s2.hashCode());


//        ZonedDateTime india =
//                ZonedDateTime.now(
//                        ZoneId.of("Asia/Kolkata")
//                );
//
//        System.out.println(india);

        LocalDate today =
                LocalDate.now();

        System.out.println(today);

        // Use correct pattern symbols: dd - day of month, MM - month, yyyy - year
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        // Format the ZonedDateTime instance
        String formatt = today.format(formatter);
        System.out.println(formatt);
    }
}
