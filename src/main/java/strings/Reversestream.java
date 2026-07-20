package strings;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Reversestream {
    public static void main(String[] args) {
        String str = "janavi,manavi,tanavi,madam,civic,masam";
        String[] words = str.split(",");
//        for (String word : words) {
//            StringBuilder sb = new StringBuilder(word);
//            sb.reverse();
//            System.out.println(sb.toString());
//        }
        //stream
        String arr = Arrays.stream(str.split(","))
                .map(word -> new StringBuilder(word).reverse().toString())
                .collect(Collectors.joining(" "));

        List<String> revlist= Arrays.asList();
        System.out.println(arr);

        //start ends count
//        long countstartend=Arrays.stream(str.split(","))
//                .filter(w->w.length()>1 && w.charAt(0)==(w.charAt(w.length()-1)))
//                .count();
//        System.out.println("Count of start end "+countstartend);

        //count palindrome
        long countpali = Arrays.stream(str.split(","))
                .filter(Reversestream::palicheck)
                .count();
        System.out.println("Number of palindromes: " + countpali);
    }
    public static boolean palicheck (String word){
        String rev= new StringBuilder(word).reverse().toString();
        System.out.println(rev);
        return word.equals(rev);

    }



    }


