package TestNG;

import com.google.gson.Gson;
import groovyjarjarantlr4.v4.codegen.model.SrcOp;
import json.Object;
import org.testng.annotations.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
//@Listeners(MyAnnotationTransform.class)
@Listeners({TestListener.class,MyAnnotationTransform.class})
public class Annoatations {

    @Test(groups = {"smoke", "regression"})
    public void testCase1() {
        System.out.println("Running test case 1");
    }

    @Test(groups = "smoke")
    public void testCase2() {
        System.out.println("Running test case 2");
    }

    @Test(groups = "regression")
    public void testCase3() {
        System.out.println("Running test case 3");
    }

//    @DataProvider(name = "Phones")
//    public Object[][] data1(){
//        return new Object[][]{
//                {"Redmi"},
//                {"Sam"},
//                {"Iphone"}
//        };
//    }
//    @Test(dataProvider ="Phones")
//    public void Search(String data){
//        Gson json=new Gson();
//        System.out.println("searched");
//    }

    @BeforeClass
    public void setUpClass() {
        System.out.println("Running BeforeClass");
    }

    @BeforeMethod
    public void setUpMethod() {
        System.out.println("Running BeforeMethod");
    }

    @Test
    public void testAddition() {
        assertEquals(add(1, 2), 3);
    }

    @Test
    public void testSubtraction() {
        assertEquals(subtract(5, 3), 2);
    }

    @AfterMethod
    public void tearDownMethod() {
        System.out.println("Running AfterMethod - cleanup after each test method");
    }

    @AfterClass
    public void tearDownClass() {
        System.out.println("Running AfterClass - cleanup after the entire class");
    }

    private int add(int x, int y) {
        return x + y;
    }

    private int subtract(int a, int b) {
        return a-b;
    }
}
