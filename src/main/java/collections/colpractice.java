package collections;

import java.util.*;

public class colpractice {
    public static void main(String[] args) {
        // Arrays.asList returns a List, not specifically an ArrayList.
        // Wrap it with new ArrayList<>(...) when an ArrayList is required.
        ArrayList<String> arrayList = new ArrayList<>(Arrays.asList("L", "YT"));
        
        LinkedList<String> list = new LinkedList<>();
        list.add("Janavi");
        list.add("  ");
        list.add("Rahul");
        list.add("Saisha");

        System.out.println(list);
        for(String name : list){
            System.out.println(name);
        }

        Iterator <String> itr=list.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }

        Set<String> set = new TreeSet<>();

        set.add("Java");
        set.add("Selenium");
        set.add("API");
        set.add("Java");

        System.out.println(set);
    }
}
