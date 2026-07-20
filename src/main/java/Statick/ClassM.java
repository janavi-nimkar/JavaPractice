package Statick;

public class ClassM {
    static void display(){
        System.out.println("Hello World");
    }
    public static void main(String[] args) {
        display();
        Test.view();
    }
}
 class Test{
    static void view(){
        System.out.println("Janavi");
    }
}