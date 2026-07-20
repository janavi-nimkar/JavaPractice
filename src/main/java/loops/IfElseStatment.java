package loops;

import java.util.Scanner;

public class IfElseStatment {
    public static void main(String[] args) {
        int a;
        System.out.println("Ënter Your Age");
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        if (a >= 18) {
            System.out.println("You are eligible for Voting");
        }
        else{
            System.out.println("You are not eligible for Voting");
        }
    }
}
