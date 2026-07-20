package lamba_expressions;

import java.util.function.Predicate;

public interface LamdaPractice {
    void main(int a,int b);

}
//class Demo12 implements LamdaFIPractice{
//    public void main(){
//        System.out.println("Basic demo");
//
//    }
//}
 class Basic{
     public static void main(String[] args) {
         int a;
         LamdaPractice lf=(m,n)->System.out.println(m+n);
         lf.main(2,3);
     }

}