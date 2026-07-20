package optional;

import java.util.Optional;

public class OptionalValue {
    public static void main(String[] args) {
    String[] str = new String[10];
    str[4]="JANAVI";
    Optional<String> checkNull = Optional.ofNullable(str[4]);
//    if(checkNull.isPresent()) {
//        String lowercaseString =str[4].toLowerCase();
//        System.out.println(lowercaseString);
//    }else
//        System.out.println("String is empty");
        checkNull.ifPresent(System.out::println);
        System.out.println(checkNull.get());
        System.out.println(str[4].toLowerCase());

}
}

