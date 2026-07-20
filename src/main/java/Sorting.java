import com.google.common.base.Strings;

import java.util.Arrays;
import java.util.List;

public class Sorting {
    public static void main(String[] args) {
        List<String> names= Arrays.asList("John","Alex","Zoe","Brian","Charlotte");
        List<String> sortnames=names.stream()
                                .sorted()
                                .toList();
        System.out.println("Sorted Names are : "+ sortnames);
    }
}
