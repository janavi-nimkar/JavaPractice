package collections;

import java.util.HashMap;
import java.util.Map;

public class practice {
    public static void main(String[] args) {
        // Create a HashMap with sample data
        HashMap<String, Integer> map = new HashMap<>();
        map.put("A", 3);
        map.put("B", 7);
        map.put("C", 1);
        map.put("D", 10);
        map.put("E", 5);
        map.put("F", 8);

        // Create a new HashMap to store filtered results
        HashMap<String, Integer> filteredMap = new HashMap<>();

        // Iterate through the HashMap and find values greater than 5
        for(Map.Entry<String,Integer> entry:map.entrySet()){
            if(entry.getValue()>5){
                filteredMap.put(entry.getKey(), entry.getValue());
            }
        }

        // Print the filtered map
        System.out.println("Values greater than 5: " + filteredMap);
    }
}
