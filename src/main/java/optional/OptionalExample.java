package optional;
//value is not present
import java.util.Arrays;
import java.util.Optional;

public class OptionalExample {
    public static void main(String[] args) {
        String[] str = new String[10];
        Optional<String> checkNull = Optional.ofNullable(str[5]);
        if(checkNull.isPresent()) {
            String lowercaseString =str[5].toLowerCase();
            System.out.println(lowercaseString);
        }else
            System.out.println("String is empty");

        Optional<String> name=Optional.of("Janavi");
//        name.isPresent(name - > System.out.println(name));

    }
}
