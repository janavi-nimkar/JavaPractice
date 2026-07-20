package TestNG;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;

public class DataProvider1 {

    @DataProvider(name = "additionData")
    public Object[][] additionData() {
        return new Object[][] {
                { 1, 2, 3 },
                { 4, 5, 9 },
                { -1, 1, 0 },
                { 0, 0, 0 }
        };
    }

    @Test(dataProvider = "additionData")
    public void testAddition(int a, int b, int res) {
        assertEquals(add(a, b), res);
    }

    @Test(dataProvider = "additionData")
    private int add(int x, int y) {
        return x + y;
    }
}
