//import Selenium.ui.Fluentwait;
//import io.github.bonigarcia.wdm.WebDriverManager;
//import io.restassured.RestAssured;
//import io.restassured.response.Response;
//import org.openqa.selenium.NoSuchElementException;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.testng.annotations.Test;
//
//import java.time.Duration;
//
//import static Selenium.FirstCase.driver;
//import static io.restassured.RestAssured.given;
//
//public class Singleton {
//    private static Singleton instance;
////
////    private WebDriver driver;
////
////    private Singleton;
////
////    public Singleton getInstance(){
////        if(instance==null){
////            this.driver=driver;
////        }
////        return null;
////    }
////}
////https://jsonplaceholder.typicode.com/users
////        GET call
////        Validate the below from API response:
////
////        That the status code is equal to ‘200’
////        That there more than ‘3’ users in the list
////        That one of the users has a name of “Ervin Howell”
//
////
////public class Singleton{
////    public void setWait() {
////        this.wait = wait;
////    }

//        @Test
//    public void getDetails(){

//        RestAssured.baseURI="https://jsonplaceholder.typicode.com/users";
//        Response response= given()
//                .queryParam("id","1")
//                .when()
//                .get(RestAssured.baseURI)
//                .then()
//                .extract()
//                .response();
//
//
//        response.then().statusCode(Integer.parseInt("200"));
//
//        response.then().body("user".);
//
//        response.then().body("name",hasitem(""))
////
////
////    }
////import Selenium.ui.Fluentwait;
////import io.github.bonigarcia.wdm.WebDriverManager;
////import org.openqa.selenium.NoSuchElementException;
////import org.openqa.selenium.WebDriver;
////import org.openqa.selenium.WebElement;
////import org.openqa.selenium.chrome.ChromeDriver;
////import org.openqa.selenium.support.ui.ExpectedConditions;
////import java.time.Duration
////}
