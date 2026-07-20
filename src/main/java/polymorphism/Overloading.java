package polymorphism;

//import static Statick.StaticTest.a;
//import static jdk.internal.org.jline.utils.Colors.s;

public class Overloading {
    public  void add(){
        System.out.println("add");
    }
    public  void add(int a,int b){
        int sum = a+b;
        System.out.println(sum);
    }
    public  int add(float a,int b,int c){
         int sum = (int) (a+b+c); //typecasting float to int
         System.out.println(sum);
        return b;
    }
    public  void add(String a,int b,int c){
        String sum = a+b+c;
        System.out.println(sum);

    }
    public static void main(String[] args) {
        Overloading s=new Overloading();
        s.add();
        s.add(4,7);
        s.add(3.0F,4,5);
        s.add("Janavi",5,6);

    }


}
