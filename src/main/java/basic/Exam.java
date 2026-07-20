package basic;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Exam {
    public static void main(String[] args) {
        DateTimeFormatter dt= DateTimeFormatter.ofPattern("dd/MM/yyy");
        LocalDate ld=LocalDate.now();
        System.out.println(dt.format(ld));
    }
}
