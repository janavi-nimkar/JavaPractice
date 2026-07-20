package nested;

public class Anonymous {
    public static void main(String[] args) {
        Demo obj2=new Demo();
        obj2.display();
    }
}

abstract class Anonymous1 {
    abstract void view();

}
 class Demo {
    void display() {
        Anonymous1 obj = new Anonymous1() {
            void view() {
                System.out.println("Hello World");
            }
        };
        obj.view();
    }
}

