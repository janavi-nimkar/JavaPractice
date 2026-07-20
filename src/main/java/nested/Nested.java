package nested;

public class Nested {
    public static void main(String[] args) {
        Outer1 o1 = new Outer1();
        Outer1.Inner1 o2= o1.new Inner1();
        o2.makeline();
        System.out.println(o1);
    }
}
class Outer1{
    class Inner1{
        void makeline(){
            System.out.println("Inner 1 make straight linw");
        }

    }

}