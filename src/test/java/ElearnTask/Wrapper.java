package ElearnTask;

public class Wrapper {
    public static void main(String[] args) {

    int a =10;
    Integer obj = Integer.valueOf(a);                   //boxing
        System.out.println("Integer object: " + obj);

    Integer obj1 = a;                                  // Auto-boxing
    System.out.println("Integer object using autoboxing: " + obj1);

    int x = obj.intValue();                           //unboxing
    System.out.println("int value: " + x);


    int y = obj;                                     //Auto-unboxing
    System.out.println("int value using auto-unboxing: " + y);

     String num = "100";

     Integer obj2 = Integer.valueOf(num);
     int m =obj2;// String to Integer

        int z = Integer.parseInt(num);// String to int
        System.out.println("int value from string: " + z);


        String num1 = obj2.toString();               // Integer to String
        System.out.println("String value from Integer: " + num1);







}
}