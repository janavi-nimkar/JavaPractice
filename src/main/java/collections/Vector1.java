package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Vector;

public class Vector1 {
    public static void main(String[] args) {

        Vector <String> list = new Vector <>();
        list.add("Epam");
        list.add("Systems");
        list.add("India");
        list.add("pvt");
        list.add("Lmt");
        list.add("Welcome");
        System.out.println(list);
        list.remove("Welcome");
        System.out.println(list);

        Iterator itr = list.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}