package JUnit;


import junit5.run.MyMath;
import org.junit.jupiter.api.*;
import org.junit.platform.suite.api.Suite;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
@Suite
public class MyMathTest {

    private MyMath math;

    @BeforeEach
    public void setUp() {
        math = new MyMath();
    }

    @AfterEach
    public void tearDown() {
        math = null;
    }

    @Test
    public void testAdd() {
        int result = math.add(2, 3);
        Assertions.assertEquals(5, result);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3})
    public void testAdd(int number) {
        int result = math.add(number, 2);
        Assertions.assertEquals(number + 2, result);
    }

    @Test
    @Disabled("Disabled until bug #42 is fixed")
    public void testDisabled() {

    }
    @RepeatedTest(5)
    void repeatedTest() {
        System.out.println("This test will run 5 times.");
        Assertions.assertTrue(true);
    }

}
