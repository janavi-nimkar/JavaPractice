package collections;


import java.util.HashMap;
import java.util.Map;

public class EntrySetExample {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
      map.put(1,"Apple");
        map.put(2,"Apple");
        map.put(3,"Apple");
        map.put(4,"Apple");

        System.out.println("Keys"+map.keySet());
        System.out.println("Values"+map.values());

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            entry.setValue(entry.getValue() + "Jan"); //you can add anything
        }

        System.out.println("Updated Map: " + map);
    }
}
