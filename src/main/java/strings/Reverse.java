package strings;

import java.util.Scanner;

import static java.util.Collections.reverse;

public class Reverse {

//    public static void main(String[] args) {
//        String str = "Madam";
//        String rev = "";
//        str=str.toLowerCase();
//        for (int i = str.length() - 1; i >= 0; i--) {
//            rev = rev + str.charAt(i);
//        }
//        System.out.println(rev);
//        if(str.equals(rev)){
//            System.out.println("String is Palindrome");
//        }
//        else {
//            System.out.println("String is not Palindrome");
//        }

        // Method to check if a string is a palindrome
        public static boolean isPalindrome(String str) {
            String reversed = new StringBuilder(str).reverse().toString();
            return str.equals(reversed);
        }

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter a string to check if it is a palindrome: ");
            String input = scanner.nextLine();

            // Check for palindrome and print the result
            if (isPalindrome(input)) {
                System.out.println("\"" + input + "\" is a palindrome.");
            } else {
                System.out.println("\"" + input + "\" is not a palindrome.");
            }

            scanner.close();
        }
    }
//    }
//}
