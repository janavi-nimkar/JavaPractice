package methodRefrences;

import java.util.function.BiFunction;
import java.util.function.Function;

class Referance {
    String Name;
    int age;

    Referance(String Name, int age) {
        this.Name = Name;
        this.age = age;
    }
}
    public class ReferanceConstructor {
        public static void main(String[] args) {
//            Function<Referance>reff=Referance::new;
            BiFunction<String, Integer, Referance> ref = Referance::new;
            Referance ref1 = ref.apply("Janavi", 1);
            System.out.println(ref1);
            System.out.println(ref.apply("John", 1));
        }

    }
