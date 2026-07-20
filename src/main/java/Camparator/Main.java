package Camparator;


//import java.util.ArrayList;
//import java.util.Collections;
//import java.util.Comparator;
//import java.util.List;
import java.util.*;

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();
        people.add(new Person("Alice", 30));
        people.add(new Person("Bob", 25));
        people.add(new Person("Charlie", 35));

        // Custom comparator to sort by name
        Comparator<Person> nameComparator = (p1, p2) -> p1.name.compareTo(p2.name);
        Collections.sort(people, nameComparator);  // Sort by name

        for (Person person : people) {
            System.out.println(person.name + ": " + person.age);
        }
    }
}
