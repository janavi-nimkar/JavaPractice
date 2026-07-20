package lamba_expressions;


import java.util.ArrayList;
import java.util.List;

public class LambaExp {
    public static void main(String[] args) {
       LambaMethod test = (a,b)->{   //Two / Multiple paratmeter
           int res=a+b;
           System.out.println("Hello");
           System.out.println(res);
       };
       test.method(8,8);



        /*List<Integer> list=List.of(2,3,4,5,6);
        for(Integer i:list){
            System.out.println(i);
        }
        list.forEach((a)-> {System.out.println(a));
                };*/

//---------------------------------------
//        LambaMethod test1=(str)->{    //Single parameter
//            str=str.toUpperCase();
//            System.out.println(str);
//        };
//        test1.show("janavi");

//---------------------------------------------------------
//        LambaMethod test2=() ->{         //Zero parameter
//            System.out.println("Hello World");
//        };
//        test2.view();

        CustomInterface customInterface = (s1,s2) -> s1 + s2;
        System.out.println(customInterface.process("Janavi","Nimkar"));
    }
}
