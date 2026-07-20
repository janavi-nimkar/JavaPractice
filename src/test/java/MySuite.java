import JUnit.CSVSourceTest;
import junit5.run.MyMath;
import org.junit.platform.runner.JUnitPlatform;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import org.junit.runner.RunWith;

//JUnit 4
@RunWith(JUnitPlatform.class)
@SelectClasses({MyMath.class})
public class MySuite {
}


//JUnit 5
@Suite
@SelectClasses({CSVSourceTest.class})
class Mytest{

}