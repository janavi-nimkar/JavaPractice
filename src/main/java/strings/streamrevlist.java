package strings;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class streamrevlist {
    public static void main(String[] args) {
        List<String> names= Arrays.asList("janaj","madam","civic","janavi");

        List<String> palidromecheck=names.stream()
                .filter(word->palindrome(word))
                .collect(Collectors.toList());

                System.out.println("Words palindrome "+palidromecheck);

                long count=palidromecheck.stream().count();
                System.out.println("Count:" +count);



    }

    public static boolean palindrome(String words){
        String pali=new StringBuilder(words).reverse().toString();
        return words.equals(pali);

    }
}
