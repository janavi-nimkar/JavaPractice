package lamba_expressions;

import java.lang.FunctionalInterface;
import java.util.ArrayList;
import java.util.function.Consumer;

@FunctionalInterface
 interface Lamda12 {
     void value(int x,String y);
//    static void view(){};
//    default void print(){} ;


}
class Lamda_Practice{
    public static void main(String[] args) {
        Lamda12 lamda12 = (x,y) -> System.out.println(x+y);
        lamda12.value(10,"Janavi");

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(9);
        numbers.add(8);
        numbers.add(1);

        Consumer<Integer> method = (n) -> { System.out.println(n); };
        numbers.forEach(method);
    }
 }

