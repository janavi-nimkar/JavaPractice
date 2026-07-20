package basic;

import java.util.Scanner;

public class Prime {
    public static void main (String args[]){
        int i, m=0,flag=0,num;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        num=sc.nextInt();
        m=num/2;

        if(num==1||num==2){
            System.out.println(num+"Is not a prime number");
        }
        else{
            for(i=2;i<m;i++){
                if(num%i==0){
                    System.out.println(num+"Is not a prime number");
                    flag=1;
                    break;
                }
            }
            if(flag==0){
                System.out.println(num+"Is a prime number");
            }
        }

    }
}
