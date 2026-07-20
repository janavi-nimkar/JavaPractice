package WrapperClass;

import java.util.ArrayList;
import java.util.List;

public class Boxing {
    public static void main(String[] args) {
        List<Integer> i=new ArrayList<>();
        //AutoBoxing primitive data types to object
        int a=100;
        Integer aw= a;
        System.out.println((aw));


        //unboxing -- object to primitive data types
        Integer ub=40;
        int ubValue = ub;
        System.out.println(ub);
    }
}
