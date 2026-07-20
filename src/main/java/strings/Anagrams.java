package strings;

import loops.If;

import java.util.Arrays;

public class Anagrams {
    public static void main(String[] args) {
        String str="Janu";
        String str1="Anju";

        str=str.toLowerCase();
        str1=str1.toLowerCase();

        if(str.length()!=str1.length()){
            System.out.println("The length of the string does not match the length of the other string");
        }
        else{
            char[] S1=str.toCharArray();
            char[] S2=str1.toCharArray();
//            System.out.println(Arrays.toString(S1));
//            System.out.println(Arrays.toString(S2));
            Arrays.sort(S1);
            Arrays.sort(S2);

            if(Arrays.equals(S1,S2)){
                System.out.println("Anagrams");
            }
            else{
                System.out.println("Not Anagrams");
            }
        }
    }
}
