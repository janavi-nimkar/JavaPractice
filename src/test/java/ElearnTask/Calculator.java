package ElearnTask;
//OverLoading
public class Calculator {
    int a;
    int b;
//    int c;
//    String name;
//    String lastName;


    void add(int a, int b){
         System.out.println(a + b);
    }

    void add(double c, double d){
         System.out.println(c + d);
    }

    void add(int a, int b, int c){
        System.out.println(a + b + c);
    }

    void add(String name, String lastName){
         System.out.println(name + lastName);
    }

    public static void main(String[] args) {
        Calculator cal = new Calculator();
        cal.add(15,15);
        cal.add(10.5,10);
        cal.add(20,15,25);
        cal.add("Hello ", "Java");
    }

}

