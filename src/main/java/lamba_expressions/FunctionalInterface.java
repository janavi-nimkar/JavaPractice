package lamba_expressions;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.*;

public class FunctionalInterface {
    public static void main(String[] args) {
        //Predicate
        Predicate<Integer> predicate = (x) -> x % 2 == 0;
        System.out.println(predicate.test(6));
        System.out.println(predicate.test(7));

        Predicate<String> predicate2 =(String)-> String.length()>5;
        System.out.println(predicate2.test("JAnavi   "));

        Predicate <Integer> even = num -> num % 2 == 0;
        System.out.println(even.test(12));

        //Functional
        Function<Integer,Integer> function = (x) -> x * 2;
        System.out.println(function.apply(6));

        Function<String, Integer> function1 = (s) -> s.length();
        System.out.println(function1.apply("Janavi"));

        //Consumer
        Consumer<String> consumer=(str)-> System.out.println(str);
        consumer.accept("Janavi");

        Consumer<Integer> consumer1 = (a)-> System.out.println(a);
        consumer1.accept(6);

        //Supplier
        Supplier<Integer> supplier= ()-> 8;
        System.out.println(supplier.get());

        Supplier<String> supplier1= ()-> "Hello Janavi";
        System.out.println(supplier1.get());

        //Bi-functional
        BiFunction<Integer,Integer,Integer> biFunction=(a,b)->a+b;
        System.out.println(biFunction.apply(6,7));

        BiFunction<String,String,String> biFunction1=(a,b)-> a.toLowerCase()+b.toLowerCase();
        System.out.println(biFunction1.apply("HELLO", "JANAVI"));

        //bi-consumer
        BiConsumer<String ,Integer> biConsumer=(name,age)->System.out.println(name.length());
        biConsumer.accept("janavi",8);

        BiConsumer<String ,Integer> biConsumer1=(name,age)->System.out.println(name+age);
        biConsumer.accept("Janavi Nimkar",23);

        BiConsumer<Integer ,Integer> biConsumer2=(x,y)->System.out.println(x+y);
        biConsumer2.accept(6,7);

        //Unary Operator
        UnaryOperator<Integer> unaryOperator=(a)->a*2;
        System.out.println(unaryOperator.apply(6));

        //Binary Operator
        BinaryOperator<Integer> binaryOperator=(a,b)->a*b;
        System.out.println(binaryOperator.apply(15,30));

        BinaryOperator<String> binaryOperator1=(str5,str6)->str5+str6;
        System.out.println(binaryOperator1.apply("HELLO","JANAVI"));

        //Comparator
        Comparator<Integer> comparator=(a,b)->a+b;
        System.out.println(comparator.compare(5,6));

        Comparator<String> stringComparator=(str1,str2)->str1.compareTo(str2);
        System.out.println(stringComparator.compare("HELLO","JANAVI"));

        List<String> stringList=new ArrayList<String>();
        stringList=List.of("Janavi","Manavi","Tanavi");
        Comparator<String>stringComparator1= Comparator.comparing(String::length);
        System.out.println(stringComparator1);
        System.out.println(stringList);
        System.out.println(stringComparator1.compare("HELLO","JANAVI"));

    }
}
