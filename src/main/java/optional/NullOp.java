package optional;

import java.util.Optional;

public class NullOp {
    public static void main(String[] args) {
        String[] strings = new String[5];
        strings[2] = "HELLO";
        Optional<String> stringOptional = Optional.ofNullable(strings[2]);
        if(stringOptional.isPresent()) {
            String lowercaseString = strings[2].toLowerCase();
            System.out.println(lowercaseString);
            System.out.println(stringOptional.get());
        }
        else
            System.out.println(strings[0]+"NUll value");
    }
}
