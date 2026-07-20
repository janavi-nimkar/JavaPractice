package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public class Arraylist1 {
    public static void main(String[] args) {

        ArrayList list = new ArrayList<>();
        list.add("Janavi");
        list.add(30);
        list.add(20);
        list.add(10);
        list.remove(2);

//      Collection<String> names = Arrays.asList("John", "Jane", "Doe");
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        ArrayList l1=new ArrayList();
        l1.add(1);
        l1.add(3);
        l1.add(4);

        Iterator it=l1.iterator();
        while (it.hasNext()){
            System.out.println(it.next());
        }

        for (Object value:l1){
            System.out.println(value);

        }


//        System.out.println(list);
//        list.clear();
//        list.size();
//        Iterator itr=list.iterator();
//        while(itr.hasNext()) {
//            System.out.println(itr.next());


//        ArrayList al=new ArrayList();
//        al.add("X");
//        al.add("Y");
//        al.add("Z");
//        al.add(20);
//        al.remove(2);
//        System.out.println(al);
//        System.out.println(al.add("MMM"));
//        System.out.println(al);
//        al.remove("MMM");
//        System.out.println(al);
//        System.out.println(al.contains("X"));
//        System.out.println(al.isEmpty());
//        System.out.println(al.size());
//
//        list.addAll(al);
//        System.out.println(list);


        }

    }
