package lamba_expressions;

import java.util.function.*;
import static java.util.Optional.empty;

public class FIPractice {
    public static void main(String[] args) {
        Predicate <Integer> pr = (a) -> a>5;
        System.out.println(pr.test(10));

        Predicate <String> pred = (b) -> b.length()>3;
        System.out.println(pred.test("JANAVI"));


        Function <Integer,Integer> func=(a)-> 10+a;
        System.out.println(func.apply(6));

        Function<String,Integer> funct=(b) -> b.length();
        System.out.println(funct.apply("janavi"));


        Consumer<Integer> con=(a) -> System.out.println(a);
        con.accept(5);

        Consumer<String> str=(st)-> System.out.println(st);
        str.accept("Janavi Nimkar");


        Supplier<Integer> sup=() -> 8;
        System.out.println(sup.get());
        Supplier<String> strr=() ->"Epam Systems";
        System.out.println(strr.get());


        BiFunction<Integer,Integer,Integer> bif= (m,n) -> m+n ;
        System.out.println(bif.apply(2,5));
        BiFunction<String,Integer,Integer> biff=(o,p) -> o.length() + p;
        System.out.println(biff.apply("Systems",5));
    }
}
