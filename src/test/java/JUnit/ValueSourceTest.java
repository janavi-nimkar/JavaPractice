package JUnit;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ValueSourceTest {

    @ParameterizedTest
    @ValueSource(strings ={"Apple","Banana","Grapes","Watermelons"})
    public void Fruits(String fruit) {
        assertTrue(fruit.length() > 0);
        Assertions.assertNotNull(fruit);

    }
    @ParameterizedTest
    @ValueSource(strings={"Janu","Manu","Tanu"})
    public void nickNames(String name1){
        Assertions.assertTrue(name1.endsWith("u"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"Janavi,Sanavi"})
    public void Names(String name){
        Assertions.assertTrue(name.length()>0);
    }

    @ParameterizedTest
    @ValueSource(ints = {1,2,3})
    public void Sum(int num){
        int result=num +2;
        Assertions.assertEquals(result,num+2);

    }

    @ParameterizedTest
    @ValueSource(ints = {1,2,3,4})
    public void no(int nos){
        assertTrue(nos<5);
    }

    @ParameterizedTest
    @ValueSource(ints = {1,2,3,4,5})
    public void Values(int value ){
            Assertions.assertNotNull(value);
            Assertions.assertTrue(value>0);
            Assertions.assertFalse(value>10);
        }


}
