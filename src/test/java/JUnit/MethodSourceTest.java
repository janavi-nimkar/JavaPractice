package JUnit;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class MethodSourceTest {

    @ParameterizedTest
    @MethodSource( "Display")
    void testWithMethods(String str1,
                         String str2,
                         String str3){
        Assertions.assertEquals(str3,str1 + str2);
    }
    public static Stream<Arguments>Display(){
        return Stream.of(
                Arguments.of("Good","Best","GoodBest"),
                Arguments.of("Never","Rest","NeverRest")
        );
    }

    @ParameterizedTest
    @MethodSource("View")
    public void Test(int a){
     Assertions.assertTrue(a>1);
    }
    public static Stream<Arguments> View(){
        return Stream.of(
        Arguments.of(2)
        );
    }

}
