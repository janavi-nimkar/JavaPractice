package ElearnTask;

public class Demo1 {

    public static void main(String[] args) {

        int x = Integer.parseInt("200");   //int
        Integer y = Integer.valueOf("200");   //Integer
        System.out.println("x: " + x);
        System.out.println("y: " + y);

        Integer a = 127;
        Integer b = 127;

        System.out.println(a == b);

        Integer a1 = 128;
        Integer b1 = 128;

        System.out.println(a1 == b1);
    }
}
