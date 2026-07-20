package collections;

import java.util.*;

public class LinkedListSet<S> {
    public static void main(String[] args) {
        Set<String> ls =new HashSet<>();
        ls.add("D");
        ls.add("B");
        ls.add("A");
        System.out.println(ls);
        ls.remove("D");
        System.out.println("LinkedListSet"+ ls);
        Iterator<String> its=ls.iterator();
        while (its.hasNext())
            System.out.println(its.next());

        Set<String> ts =new TreeSet<>();
        ts.add("D");
        ts.add("B");
        ts.add("A");
        ts.add("M");
        ts.add("D");
//        System.out.println(ts);
        System.out.println(ts);
        ts.remove("D");
//        ts.addAll(ls);
        System.out.println("TreeSet"+ ts);
        Iterator<String> itc=ls.iterator();
        while (itc.hasNext())
            System.out.println(itc.next());

        Iterator it=ls.iterator();
        while(it.hasNext())
            System.out.println(it.next());
    }
}
