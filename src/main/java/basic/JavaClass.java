package basic;

//Creating constructor
//public class JavaClass {
//    public static void main(String[] args) {
//        Test test = new Test("Janavi",23);
//        test.display();
//    }
//}
//class Test{
//    String Name ;
//    int Age;
//
//    public Test(String Name, int i) {
//        this.Name = Name;
//        this.Age = i;
//    }
//
//    public void display(){
//        System.out.println("Name : "+Name);
//        System.out.println("Age : "+Age);
//    }
//
//}
//===========================================================


// By passing arguments to medhods and values to method calling
//public class JavaClass {
//    public static void main(String[] args) {
//        Test test = new Test();
//        test.display("Janavi",23);
//    }
//}
//class Test {
//    String Name;
//    int Age;
//
//    public void display(String Name, int Age) {
//        System.out.println("Name : " + Name);
//        System.out.println("Age : " + Age);
//    }
//}
//==============================


// BY direct assinging values
//public class JavaClass {
//    public static void main(String[] args) {
//        Test test = new Test();
//        test.Name="Janavi";//direct assign no need to create constructor
//        test.Age=23;
//        test.display();
//    }
//}
//class Test {
//    String Name;
//    int Age;
//
//    public void display() {
//        System.out.println("Name : " + Name);
//        System.out.println("Age : " + Age);
//    }
//}
//====================================
// by using static method

import static basic.Test.display;
public class JavaClass {
    public static void main(String[] args) {

        display("Janavi",23);
    }
}
class Test {
    String Name;
    int Age;

    static void display(String Name, int Age) {
        System.out.println("Name : " + Name);
        System.out.println("Age : " + Age);
    }
}