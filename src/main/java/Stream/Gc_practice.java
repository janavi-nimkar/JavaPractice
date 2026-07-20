package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public class Gc_practice {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,2,3,4,5,6,7,8,9);

        List<Integer> addbynum =
                list.stream().map(n->n+2).collect(Collectors.toList());
        addbynum.forEach(System.out::println);

        //odd even
        List l2=list.stream().filter(n->n%2==0).toList();
        l2.forEach(System.out::println);

//Sum of all Numbers
        int l3=list.stream()
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println(l3);


        //Maximum value or you can throw error
        int maxvalue =list.stream().mapToInt(Integer::intValue).max().orElseThrow();
        System.out.println(maxvalue);

        //sum
        List<Integer> evenNumbers = list.stream()
                .filter(num -> num % 2 == 0)
                .collect(Collectors.toList());
        evenNumbers.forEach(System.out::println);
        System.out.println("Even numbers: " + evenNumbers);

        //counting number strings
        List <String> names=Arrays.asList("Apple","Orange","Pineapple","Custurdapple");
        char searchChar='a';
        long count=names.stream()
                .filter(str->str.contains(String.valueOf(searchChar)))
                .count();
        System.out.println("number of Strings containing 'a'count"+count);

        //counting startwith startwiths
//        char search='a';
        long count1 =names.stream()
                .filter(str->str.startsWith(String.valueOf('a')))
                .count();
        System.out.println("Starts with" + count1);


        //Uppercase
        List<String> upperCase=names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("Uppercase" + upperCase);


        //Average
        OptionalDouble average=list.stream()
                .mapToInt(Integer::intValue)
                .average();
        System.out.println("Average"+ average);

        //sorted strream
        List<String> sorted=names.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Sorted names :"+ sorted);


        //max string
        Optional<String>longstr=names.stream()
                .max((str1,str2) -> str1.length() - str2.length());
        System.out.println(" max String :" + longstr);

        //second largest
        Optional<Integer> secondLarg=list .stream().sorted((n1,n2) -> n2-n1)
                .skip(1)
                .findFirst();
        System.out.println("Second Largest :"+secondLarg);

        //List of square
        List <Integer> square=list.stream().map(n->n*n)
                .collect(Collectors.toList());
        System.out.println("List of orginal"+list);
        System.out.println("List of square "+square);

        //Product of all
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        int product = list.stream()
                .reduce(1, (a, b) -> a * b);
        System.out.println("Product of all elements: " + product);

        //prime number
//        List<Integer> primes=list.stream().filter(Main::isPrime).collect(Collectors.tolist())
//        List<Integer> primes = numbers.stream()
//                .filter(Main::isPrime)
//                .collect(Collectors.toList());
//        System.out.println("Prime numbers: " + primes);
//    }
//
//    private static boolean isPrime(int n) {
//        if (n <= 1) {
//            return false;
//        }
//        for (int i = 2; i <= Math.sqrt(n); i++) {
//            if (n % i == 0) {
//                return false;
//            }
//        }
//        return true;
//    }









    }
}


