package JUnit;

import  junit5.JunitExample;
import org.junit.Test;
import org.junit.jupiter.api.Assertions;

import static org.junit.jupiter.api.Assertions.assertEquals;
public class JunitExampleTest {

    JunitExample junitExample ;

    @Test
    public void Add(){
        Assertions.assertEquals(22,junitExample.Add(10,12));
        return;

    }
}
