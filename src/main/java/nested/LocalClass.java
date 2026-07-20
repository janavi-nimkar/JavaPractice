package nested;

//public class LocalClass {
//    private int data = 80;
//
//    void demo() {
//        class Inner {
//            void msg() {
//                System.out.println(data);
//            }
//        }
//        Inner obj2 = new Inner();
//        obj2.msg();
//
//    }
//    public static void main (String args[]){
//        LocalClass obj = new LocalClass();
//        obj.demo();
//    }
//}

class Outer{
    private int num=100;
    void show(){
        class Inner{
            void view()
            {
                System.out.println(num);
            }
        }
        Inner obj = new Inner();
        obj.view();
    }
    public static void main(String[] args) {
        Outer obj1 = new Outer();

        obj1.show();
    }
}