package annotation;
import java.util.stream.Collectors;
import javax.swing.*;
import java.util.stream.Collectors;

public class Mainly{

    public static void main(String[] args) {
        Amnp obj = new Amnp();

        Class<Amnp> clazz = Amnp.class;
        Author author = clazz.getAnnotation(Author.class);

        System.out.println("Name: " + author.name());
        System.out.println("Date: " + author.date());

//        Box stringBox =
//                new Box("Hello");
//
//        String value = stringBox.getValue();
//        System.out.println("Value: " + value);

    }
}


 class RemoveDuplicates {

    public static void main(String[] args) {

        String input = "programming";

        String result = input.chars()
                .mapToObj(c -> (char) c)
                .distinct()
                .map(String::valueOf)
                .collect(Collectors.joining());

        System.out.println(result);
    }
}
