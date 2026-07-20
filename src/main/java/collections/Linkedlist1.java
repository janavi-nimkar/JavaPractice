package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public class Linkedlist1 {
    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<>();
        list.add("Janavi");
        list.add("Pooja");
        list.add("Yamini");
        list.add("Dhanu");
        list.remove("Dhanu");
        System.out.println(list);

        Iterator itr = list.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}