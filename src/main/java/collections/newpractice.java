package collections;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class newpractice {
    public static void main(String args[]){

        List <String> list= Arrays.asList("Janavi","Manavi","Tanavi","Pooja","Yamini");
        list.forEach(list1->System.out.println(list1));
        list.stream().forEach(System.out::println);

        list.stream()
                .filter(words->words.endsWith("i"))
                .map(String::toUpperCase)
                .forEach(System.out::println);


        List<Integer> numbers = Arrays.asList(10, 42, 23, 34, 55,16);

//        // Sum of all numbers using reduce
//        int sum = numbers.stream()
//                .reduce(0, Integer::sum);
//        System.out.println("Sum: " + sum);
//
//        // Check if any number is even
//         boolean hasEven = numbers.stream().anyMatch(num -> num % 2 == 0);
//        System.out.println("Has even number? " + hasEven);

        List<Integer> num=numbers.stream()
                .filter(n->n%2==0)
                .collect(Collectors.toList());
        System.out.println(" Even : "+num);

        List<Integer> num1=numbers.stream()
                .filter(n->n%2!=0)
                .collect(Collectors.toList());
        System.out.println(" Old : "+num1);

        //2 nd larger
        Optional<Integer> sh=numbers.stream()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();
        System.out.println(sh);

        //largest
        Optional<Integer> sh1=numbers.stream()
                .sorted(Comparator.reverseOrder())
                .findFirst();
        System.out.println(sh1);

        //small
        Optional<Integer> sh2=numbers.stream()
                .sorted(Comparator.naturalOrder())
                .findFirst();
        System.out.println(sh2);

        //
        Optional<Integer> sh3=numbers.stream()
                .sorted(Comparator.naturalOrder())
//                .limit(1)
                .skip(4)
                .findFirst();
        System.out.println(sh3);
    }
}
