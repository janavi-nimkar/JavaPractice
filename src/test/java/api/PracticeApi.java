package api;

//import annotation.Test;
//import annotation.Test;
//import jdk.jfr.ContentType;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Disabled;

import static io.restassured.RestAssured.*;
import static org.hamcrest.CoreMatchers.equalTo;
public class PracticeApi {

    @Test
    public void postdetails() {

        String data =
                "{\n" +
                "    \"id\": 50,\n" +
                "    \"name\": \"ramboi\",\n" +
                "    \"photoUrls\": [],\n" +
                "    \"tags\": []\n" +
                "}";
        given()
                .contentType(ContentType.JSON)
                .body(data)
                .when()
                .post("https://petstore.swagger.io/v2/pet")
                .then()
                .statusCode(200)
                .statusLine("HTTP/1.1 200 OK")
                .body("id", equalTo(50))
                .body("name", equalTo("ramboi"));
    }

    @Test
//    @Disabled("Skipping external network test - requires proxy or mock")
    public void getDetails(){



        RequestSpecification requestSpec = new RequestSpecBuilder()
                .setBaseUri("https://reqres.in")
                .setContentType(ContentType.JSON)
                .build();

        ResponseSpecification responseSpec = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON)
                .build();

        given()
                .spec(requestSpec)
                .when()
                .get("/api/users/2")
                .then()
                .spec(responseSpec);

        System.out.println("Get request executed successfully.");
        System.out.println("Response: " + responseSpec.toString());

//        var response=
//                given()
//                .contentType(ContentType.JSON)
//                .queryParam("id",50)
//                .when()
//                .get("https://petstore.swagger.io/v2/pet")
//                .then()
//                .statusCode(405)
//                .statusLine("HTTP/1.1 405 Method Not Allowed");


//              String prettyResponse =  response.log().body()
//                .extract().asPrettyString();
//        System.out.println(prettyResponse);

    }
    @Test
    public void putdetails() {

        String data = "{\n" +
                "    \"id\": 50,\n" +
                "    \"name\": \"jojo\",\n" +
                "    \"photoUrls\": [],\n" +
                "    \"tags\": []\n" +
                "}";
        String response = given()
                .contentType(ContentType.JSON)
                .body(data)
                .when()
                .put("https://petstore.swagger.io/v2/pet")
                .then()
//                .statusCode(400)
//                .statusLine("HTTP/1.1 400 Bad Request")
                .body("name", equalTo("jojo")).extract().asPrettyString();
        System.out.println(response);
    }


    @Test
    public void deleteDetails(){
        String responses=given()
                .spec(requestSpecification)
                .pathParams("id",5)
                .when()
                .delete("https://petstore.swagger.io/v2/pet/1")
                .then()
                .spec(responseSpecification)
                .extract()
                .asPrettyString();
        System.out.println(responses);



    }

}


