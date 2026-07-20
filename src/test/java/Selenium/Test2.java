package Selenium;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.hasItem;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.hasSize;

public class Test2 {
//
//
//    @Test
//    public void getDeatails(){
//        RestAssured.baseURI="";
//
//        Response response=given()
//                .when()
//                .get()
//                .then()
//                .extract()
//                .response();
//
//        response.then().body("name",hasItem(greaterThan));
//
//    }

        @Test
        public  void view() {
            RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

            // Make the GET request
            Response response = given()
                    .when()
                    .get("/users")
                    .then()
                    .extract()
                    .response();

            response.then().statusCode(200);

            // Check that there are more than 3 users
            response.then().body("$",hasItem(greaterThan(3)));


            response.then().body("name", hasItem("Ervin Howell"));

            
        }

}

