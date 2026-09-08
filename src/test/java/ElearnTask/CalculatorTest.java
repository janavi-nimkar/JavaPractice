package ElearnTask;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.Assert.assertEquals;

public class CalculatorTest {

    @Test
    void addTest(){
        int res = 10 +20;
        assertEquals(30,res);
    }

    @Test
    void subTest(){
        int res = 20 - 10;
        assertEquals(10,res);
    }

//    @Test
    @ParameterizedTest
    @ValueSource(strings = {"Chrome", "Firefox", "Edge"})
    void browserTest(String browser) {

        System.out.println(browser);
    }

}
