package Stream;

 import java.util.Arrays;

public class practice {
    public static void main(String[] args) {
        // Example array
        String[] array = {"Apple", "Banana", "Cherry", "Date", "Elderberry"};

//        // Method 1: Accessing directly using the array length
//        String lastElementDirect = array[array.length - 1];
//        System.out.println("Last element (direct access): " + lastElementDirect);

        // Method 2: Using Streams (Java 8)
        String lastElementStream = Arrays.stream(array)
                .reduce((first, second) -> first) // Reduce to the last element
                .orElse(null); // Default value if array is empty
        System.out.println("Last element (using streams): " + lastElementStream);


    }
}

