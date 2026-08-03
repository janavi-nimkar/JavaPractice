package Stream;
import javax.print.attribute.standard.MediaSize;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.Collections;

import static java.lang.System.out;
import static java.util.stream.Collectors.toList;
//import static java.util.stream.Nodes.collect;

public class Basic {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5,6);
        List<Integer> max1 = Collections.singletonList(numbers.stream().mapToInt(Integer::intValue).sum());
//                        .filter(num->num%2==0)
//                        .map(n->n*n)
//                .collect(toList());
        out.println("Sum: " + max1);

        List<Integer> numb=Arrays.asList(1,2,3,4,5,6);
        List<Integer> stream1=numb.stream().filter((x->x%2==0))
                        .collect(toList());
        out.println(stream1);

        List <Integer> listJan=Arrays.asList(11,22,33,44,55,66);
        List <Integer> janu= listJan.stream().filter(n->n>10).map(n->n*n).collect(toList());
        System.out.println(janu);


//        List<String > name=Arrays.asList("Janavi","Manu","Aaaanu");
//        String up = name.stream()
//                .min(Comparator.comparingInt(String::length))
//                        .orElse(null);
//                .map(String::toUpperCase)
//                .sorted()
//                .max((s1,s2)->s1.length()-s2.length()))
//                .collect(Collectors.joining());
//        System.out.println(up+"STring short");
//
//
//        List<Integer> num = Arrays.asList(3, 4,7,3, 5, 6, 7);
//        List<Integer> into = num.stream()
//                .map(n->n*n*n)
//                .collect(Collectors.toList());
//        System.out.println("original: " +num );
//        System.out.println("square: " +into );
//    }


//        List<String> list=Arrays.asList("jana","an","ankita","ant");
////        String  prefix="a";
//        List<String> ls= list.stream()
//                .filter(n->n.startsWith("a"))
//                .collect(Collectors.toList());
//        System.out.println(ls);
//
//        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
//        int Product = numbers.stream()
//                .mapToInt(Integer::intValue)
//                .reduce(0, (a, b) -> a + b);
//        System.out.println(Product);
//
//
//        List<Integer> numbers1 = Arrays.asList(1, 2, 3, 4, 5, 6);
//        int Sum = numbers1.stream()
//                .mapToInt(Integer::intValue)
////                .reduce(1,(a,b)->a+
//                .sum();
//        System.out.println(Sum);
//        List<String> list = Arrays.asList("Apple", "Banana", "Cherry", "Kiwi");
//        String fruit = "Banana";
//        boolean fruitthat =list.stream()
//                .anyMatch(s -> s.equals(fruit));
//        System.out.println(fruitthat);


//        int minl=5;
//        List<String> great=list.stream()
//                .filter(s->s.length()>minl)
//                .collect(Collectors.toList());
//        System.out.println(great);

//        Optional<String>max=list.stream()
//                .min(Comparator.comparing(String::length));
//        System.out.println(max);

//        Collections.reverse(list);
//        System.out.println(list);//reverse

//        List<Integer> numbers1 = Arrays.asList(1, 2, 3, 4, 5, 6);
//        List<Integer> odd= numbers1.stream()
//                .filter(l->l%2!=0)
//                .distinct()
//                .collect(Collectors.toList());
//        System.out.println(odd);// odd

//        List<Integer> numbers1 = Arrays.asList(1, 2, 3, 4, 5, 6);
//        int odd= numbers1.stream()
//                .filter(s->s%2 !=0)
//                .mapToInt(Integer::intValue)
//                .sum();
//        System.out.println(odd +"  Odd number");//sum of odd numbers

//        List<String> list1 = Arrays.asList("apple", "banana", "kiwi", "orange", "pear");
//        List<String> list2 = Arrays.asList("banana", "orange", "grape", "watermelon");
//        List<String> intersect=list1.stream()
//                .filter(list2::contains)
//                .collect(Collectors.toList());
//        System.out.println(intersect +" Intersection ");

//        List<String> list1 = Arrays.asList("apple", "banana", "kiwi", "orange", "pear");
//        List<String> vowel=list1.stream()
//                .filter(s->s.matches("^[aeiouAEIOU].*"))
//                .collect(Collectors.toList());
//        System.out.println(vowel+" Vowels");

//        List<String> list1 = Arrays.asList("apple", "banana", "kiwi", "orange", "pear");
//        String vowel=list1.stream()
//                .collect(Collectors.joining(","));
//        System.out.println(vowel);

//        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);
//        List<Integer> list2 = Arrays.asList(4, 5, 6, 7, 8);
//        List<Integer> union=Stream.concat(list1.stream(),list2.stream())
//                          .distinct()
//                        .collect(Collectors.toList());
//        System.out.println(union);
//
//        List<String> strings = Arrays.asList("apple", "banana", "kiwi", "orange", "pear", "strawberry", "watermelon");
//        List<String> dupl = strings.stream()
//                .filter(s -> s.length() != s.chars().distinct().count())
//                .collect(Collectors.toList());
//        System.out.println(dupl);//duplicate count
//
//        List<String> strings1 = Arrays.asList("apple", "banana", "kiwi", "orange", "pear", "strawberry", "watermelon");
//        boolean dupl1 = strings.stream()
//                .map(String::length)
//                .distinct()
//                .count()==1;
//        System.out.println(dupl1);

//        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);
//        int k=4;
//        Optional<Integer> kth=list1.stream()
//                .sorted()
//                .skip(k-1)
//                .findFirst();
//        System.out.println((kth.isPresent() ? kth.get() :"NA"));

    }
}
