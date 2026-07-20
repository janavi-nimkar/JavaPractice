package methodRefrences;

import java.util.function.BiFunction;

public class Test1 {
     String Name;
     int age;

     Test1(String Name, int age) {
         this.Name = Name;
         this.age = age;
     }

    public static void main(String[] args) {
         BiFunction<String ,Integer,Test1> by = Test1::new;
          Test1 t1 = by.apply("Janu",1);
          System.out.println(t1.Name+t1.age);


//
//        BiFunction<String, Integer, Test1> biFunction = (name, age) -> new Test1(name,age) ;
//        BiFunction<String, Integer, Test1> biFunction1 = Test1::new;
//        Test1 test1 = BiFunction.apply("Janavi",23);
//        System.out.println(test1);

    }
}
