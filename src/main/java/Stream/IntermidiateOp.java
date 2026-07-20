package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class IntermidiateOp {
    public static void main(String args[]) {
        List<String> names = Arrays.asList("Heye", "Howe","cute", "Are", "Brya","Cute","Hute");
        List<String> l = names.stream()
                .filter(name -> name.endsWith("e") && name.startsWith("H") )
//              .filter(name -> name.startsWith("A"))
                .map(String::toUpperCase)
                .sorted()  //sorted(comparator,reverseOrder())
                .limit(8)
                .skip(1) // remove ARE
                .distinct()
                .collect(Collectors.toList());
        System.out.println(l);
//        names.stream().forEach(name -> System.out.println(l));


        //---------------------------------------------

        List<String> list = (Arrays.asList("AA", "BBA", "CCA"));
        List<String> list3 = list.stream()
                .filter(listr -> listr.startsWith("A"))
                .map(String::toLowerCase)
                .collect(Collectors.toList());
        System.out.println(list3);



        //------------------------------------------------
        List<Integer> list2 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> Ls = list2.stream()
                .filter(n -> n % 2 == 0) //filter()
                .filter(n -> n<8)
                .map(n -> n + 2)
                .collect(Collectors.toList());

        System.out.println(Ls);



        //================================

        List<List<String>> listOfLists = Arrays.asList(
                Arrays.asList("AAA", "B"),
                Arrays.asList("C", "D"),
                Arrays.asList("dd","FF")
        );
        System.out.println(listOfLists);
//        List<List<String>> res = listOfLists.stream()
//                .map(a->a) //map()
//                .collect(Collectors.toList());
//        System.out.println(res);

        List<String> flat = listOfLists.stream()
                .flatMap(List::stream)//.flatMap(l1->l1.stream())
                .map(String::toLowerCase)
                .collect(Collectors.toList());
        System.out.println(flat);


    }
}