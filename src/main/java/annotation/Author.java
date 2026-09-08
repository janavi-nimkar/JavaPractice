package annotation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface Author {
    String name();

    String date();
}

@Author ( name="Janavi", date="12/06/2024")
class Amnp {

}
