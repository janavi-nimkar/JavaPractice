package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TerminalOp {
    public static void main(String args[]){
        List<Integer> Num= Arrays.asList(10,20,30,40,50,60,70,80);
        System.out.println("Given Numbers are : ");
        Num.stream()
//                .forEach(System.out::println);
        .forEach(l->System.out.println(Num));

        //convert stream to list
        List<Integer> evenNum=Num.stream()
                .filter(n-> n%2==0 && n>5)
                .collect(Collectors.toList());
        System.out.println("Even Numbers are :"+evenNum);

        //reduce: Calculate the sum of num
        Optional<Integer> sum=Num.stream()
                .reduce(Integer::sum);
        System.out.println(sum);

        //checking
        boolean isEven= Num.stream()
                .anyMatch(n -> n%2==0);
        System.out.println("Any even numbers"+ isEven);

        //max num
        Optional<Integer>max=Num.stream()
                .max(Integer::compare);
        System.out.println("Max Numbers : "+max);

        //min
        Optional<Integer> min=Num.stream()
                .min(Integer::compare);
        System.out.println("Min Numbers : "+min);


    }

}
