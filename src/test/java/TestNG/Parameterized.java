package TestNG;

//import org.junit.Test;
import com.google.gson.Gson;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterized {

    @Test
    @Parameters({"username", "password"})
    public void testLogin(String username, String password) {
        System.out.println(username);
        System.out.println(password);

    }
    @Test
    @Parameters({"2","5"})
    public int add(int a, int b){
        System.out.println(a+b);
        return a+b;
    }

    @Test(dataProvider = "Phones")
    public void Search(String data) {
        Gson json = new Gson();
        System.out.println("searched");
    }
}



