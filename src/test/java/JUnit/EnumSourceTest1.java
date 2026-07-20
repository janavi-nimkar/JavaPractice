package JUnit;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

//import static JUnit.EnumSourceTest.Colors.WHITE;
import static java.awt.Color.BLUE;
import static java.awt.Color.PINK;


public class EnumSourceTest1 {

    public enum Days{
                    Monday,
                    Tuesday,
                    Wednesday
            }

        @ParameterizedTest
        @EnumSource(Days.class)
        void testE(Days nam){
                Assertions.assertTrue(nam.name().length()>5);

                

        }


}

