package JUnit;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.testng.Assert;

public class EnumSourceTest {
    public static void main(String args[]){}

//    enum Colors{
//        BLUEE,
//        WHITE,
//        PINKK,
//        BLACK,
//        REDDD,
//        GREEN
//    }
//
//    @ParameterizedTest
//    @EnumSource(Colors.class)
//    void testEnum(Colors colors){
//        Assertions.assertTrue(colors.name().length()>0);
//        Assertions.assertTrue(colors.name().length()>1);
//        Assertions.assertEquals(5,colors.name().length());
//    }

    enum WorkingDay {
        Mon,
        Tue,
        Wed,
        Thur,
        Fri
    }
    @ParameterizedTest
    @EnumSource(WorkingDay.class)
    public void work(WorkingDay day){
        Assert.assertTrue(day.name().length()>1);
    }



    enum Dir{
        East,
        West,
        North,
        South
    }
    @ParameterizedTest
    @EnumSource(Dir.class)
    public void Direction(Dir dir){
//        Dir d=new Dir();

        Assert.assertEquals("East", "East");
    }
}
