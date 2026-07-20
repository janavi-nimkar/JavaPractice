package Enum;
enum Months {January, February, March, April, May, June, July, August, September, October, November, December };
public class MonthsExample {
    public static void main(String[] args) {
        Months[] month= Months.values();
        Months month1=month[0];
        Months mon=Months.January;
        System.out.println(mon); //January
        System.out.println(month1);  //January


        for(Months m:month){
            System.out.println(m+":" + m.ordinal());
        }

    }
}
