package methodRefrences;

import java.util.function.BiFunction;
import java.util.function.Function;

public class ReferanceInstance {
    public static void main(String[] args) {
//        BiFunction<Integer, Integer,Integer> add = (a, b) -> a + b;
        Arthmetic arthmetic=new Arthmetic();
        BiFunction<Integer, Integer, Integer> adder=arthmetic ::add;
        System.out.println(adder.apply(1, 2));
    }
}
class Arthmetic{
    public int add(int a, int b){

        return a+b;

    }
}


