import java.util.Arrays;
import java.util.HashSet;
import java.util.List;


        import java.util.Set;
import java.util.stream.Collectors;

        public class TechCheck {
            public static void main(String[] args) {
//                String name = "Janavi"; // Your name
//
//                // Using Streams to find unique letters (case-sensitive)
//                Set<Character> uniqueLetters = name.chars()
//                        .mapToObj(c -> (char) c)
//                        .collect(Collectors.toSet());
//
//                System.out.println("Unique letter count: " + uniqueLetters.size());
//                System.out.println("Unique letters: " + uniqueLetters);

//            String name = "Janavi"; // Your name
//            name = name.toLowerCase(); // Convert to lowercase to avoid case sensitivity
//
//            // Using Streams to find unique letters
//            Set<Character> uniqueLetters = name.chars()
//                    .mapToObj(c -> (char) c)
//                    .collect(Collectors.toSet());
//
//        System.out.println("Unique letter count: " + uniqueLetters.size());
//        System.out.println("Unique letters: " + uniqueLetters);


//                String name = "Janavi"; // Your name
//                name = name.toLowerCase(); // Convert to lowercase to avoid case differences
//
//                Set<Character> uniqueLetters = new HashSet<>();
//                for (char c : name.toCharArray()) {
//                    uniqueLetters.add(c); // Add unique letters to the set
//                }
//
//                System.out.println("Unique letter count: " + uniqueLetters.size());
//                System.out.println("Unique letters: " + uniqueLetters);


                String name1="Nimkar";
                 name1 = name1.toLowerCase();

                 Set <Character> uset=new HashSet<>();
                 for(char a:name1.toCharArray()){
                     uset.add(a);
                 }
                 
                 System.out.println(uset.size());
                System.out.println(uset);




            }


}