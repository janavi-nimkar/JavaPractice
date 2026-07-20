package JUnit;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class CSVSourceTest {

    @ParameterizedTest
    @CsvSource({
            "Blue,4",
            "Pink,4",
            "White,5"
    })
    public void testCsv(String colors,int number){
//        Assertions.assertEquals(number, colors.toUpperCase());
        Assertions.assertTrue(number>0);
        Assertions.assertFalse(number>6);
        Assertions.assertEquals(number,colors.length());

    }

    @ParameterizedTest
    @CsvSource({"1,JAnu","2,MAnu"})
    public void testo(int a,String name){
        Assertions.assertTrue(a>0);
        Assertions.assertTrue(name.length()>1);
        Assertions.assertEquals(2,name.length()-2);
    }
}
