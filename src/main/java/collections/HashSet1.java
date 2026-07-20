package collections;

import java.util.*;

public class HashSet1 {
    public static void main(String[] args) {
        Set<String> set = new LinkedHashSet<String>();
        set.add("A");
        set.add("B");
        set.add(null);
//        set.add("C");
        set.add(null);
        System.out.println(set.size());
        System.out.println(set);

        Iterator<String> it=set.iterator();
        while(it.hasNext())
          System.out.println(it.next());

        Iterator<String> it1 =set.iterator();
        while(it.hasNext()){
            System.out.println(it1.next());
        }


        TreeSet<Integer> set1 = new TreeSet<>();
        set1.add(10);
        set1.add(5);
        set1.add(20);
        set1.add(20);

        System.out.println(set1);


        Set<String> set2 = new HashSet<>();
        set2.add("L");
        set2.add("Y");
        set2.add("A");

        System.out.println(set2);
    }
}
