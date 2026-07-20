package JUnit;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;

import java.util.stream.Stream;

public class DynamicTest1 {

    @TestFactory
    Stream<DynamicTest> dynamicTestsFromStream() {
        return Stream.of(1, 2, 3, 4, 5)
                .map(number -> DynamicTest.dynamicTest("Test for " + number,
                        () -> Assertions.assertTrue(isEven(20))));
    }

    private boolean isEven(int number) {
        return number % 2 == 0;
    }



}
//*[@id="customers"]/tbody/tr[4]/td[1]/input