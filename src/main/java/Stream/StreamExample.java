package Stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

public class StreamExample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        numbers.stream()
                .filter(n->n%2==0)
                .map(n->n*2)
                .collect(Collectors.toList());

        numbers.forEach(integer -> System.out.println(integer));
        numbers.forEach(integer -> System.out.println(integer*2));


//        LongStream longStream= LongStream.of(10L,30L,40L,50);
//        LongStream longStream2= longStream
//                .filter(n->n%2==0)
//                .map(n->n*2)
//                .sorted();
//        System.out.println(longStream);



    }
}
