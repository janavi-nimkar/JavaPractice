package basic;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Demo {
    public static void main(String[] args) {

        List<Integer> l1= Arrays.asList(1,2,null,3,null,4,5,6);
        List<Integer> res= (List<Integer>) l1.stream()
                .filter(n->n!=null)
                .filter(a->a%2==0)
                .map(a->a*a)
                .collect(Collectors.toList());
        res.forEach(System.out::println);

        int a = 5;
        int b = 5;
        System.out.println(a == b); // Output: true (values are the same)

        String str1 = new String("Hello");
        String str2 = new String("Hello");
        System.out.println(str1 == str2); // Output: false

        String str3 = new String("Hello");
        String str4 = new String("Hello");
        System.out.println(str3.equals(str4)); // Output: true


    }
}
