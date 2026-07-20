package collections;

import com.sun.source.tree.Tree;

import java.util.HashMap;
import java.util.TreeMap;

public class Map {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Janavi");
        map.put(2, "Pooja");
        map.put(3, "Yamini");
        map.put(4, "Ankita");
        map.put(null, "Shrushti");
        map.put(null, "5");
        System.out.println(map);
        System.out.println(map.entrySet());
        map.remove(2);
        System.out.println(map);
        map.get(4);
        System.out.println(map.keySet());
        System.out.println(map.values());
        HashMap<String,Integer>newmap=new HashMap<>();
        for(HashMap.Entry<Integer,String> entry:map.entrySet()){
            System.out.println(entry.getKey()+" "+entry.getValue());
        }


        //--------------------------------------------------------
        TreeMap<Integer,String> mp=new TreeMap<>();
        mp.put(1, "Janavi");
        mp.put(2, "Pooja");
        mp.put(3, "Yamini");
        mp.put(4, "Ankita");
        mp.put(5, "Shrushti");
        mp.put(6, "tyu");
        System.out.println(mp.ceilingEntry(2));
        System.out.println(mp);
        System.out.println(mp.entrySet());//Set
        System.out.println(mp.keySet());//set
        System.out.println(mp.values());//set
        map.containsKey(4);
        map.containsValue("Pooja");
        map.clear();
        mp.putAll(map);
        System.out.println(mp);


     }
}

//    public static void main(String[] args) {
//        HashMap<String, Integer> map = new HashMap<>();
//        map.put("Alice", 30);
//        map.put("Bob", 25);
//        map.put("Charlie", 35);
//
//        // Find and print the key with the maximum value
//        String maxKey = getMaxKey(map);
//        System.out.println(maxKey); // Output: Charlie
//    }
//}