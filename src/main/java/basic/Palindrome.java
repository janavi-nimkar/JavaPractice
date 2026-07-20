package basic;

public class Palindrome {
    public static void main(String args[]) {


            int rem, sum = 0, temp;
            int num = 152;
            temp = num;
            while (num > 0) {
                rem = num % 10;
                sum = (sum * 10) + rem;
                num = num / 10;
            }
            if (temp == sum)
                System.out.println("Number is a Palindrome");
            else
                System.out.println("Number is not a Palindrome");
        }
    }
