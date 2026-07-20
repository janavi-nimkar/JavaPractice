package ExamTechCheck;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyCount {
    public static void main(String[] args) {

        List<String> names = Arrays.asList(
                "Bharath", "Bob", "Sushant", "Bharath", "Dima", "Tom", "Harry");

        // simpler one-liner using toMap with a merge function
        Map<String, Long> result =
                names.stream()
                        .collect(Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()));


        Map<String, Long> stringIntegerMap = names.stream().filter(name -> name.startsWith("B"))
                .collect(Collectors.groupingBy(name -> name, Collectors.counting()));
        String name = names.stream().filter(N -> N.startsWith("S")).findFirst().orElse(null);
        System.out.println(result);
        System.out.println(stringIntegerMap);
    }
}