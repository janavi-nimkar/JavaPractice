package Generics;

import java.util.ArrayList;

public class GenericInt {
    public static void main(String[] args) {
        ArrayList <Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        System.out.println(list);
        int a= list.get(2);
        System.out.println(a);
    }
}
