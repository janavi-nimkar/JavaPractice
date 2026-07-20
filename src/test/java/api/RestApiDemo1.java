package api;

//import annotation.Test;
//import annotation.Test;
//import jdk.jfr.ContentType;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.startsWith;

public class RestApiDemo1 {

    @Test
    public void postdetails() {

        String data = "{\n" +
                "  \"id\": 1,\n" +
                "  \"category\": {\n" +
                "    \"id\": 101,\n" +
                "    \"name\": \"Tiger\"\n" +
                "  },\n" +
                "  \"name\": \"Tiger\",\n" +
                "  \"photoUrls\": [\n" +
                "    \"string\"\n" +
                "  ],\n" +
                "  \"tags\": [\n" +
                "    {\n" +
                "      \"id\": 109,\n" +
                "      \"name\": \"Tiger\"\n" +
                "    }\n" +
                "  ],\n" +
                "  \"status\": \"available\"\n" +
                "}";
        given()
                .contentType(ContentType.JSON)
                .body(data)
                .when()
                .post("https://petstore.swagger.io/v2/pet")
                .then()
                .statusCode(200)
                .statusLine("HTTP/1.1 200 OK")
                .body("id", equalTo(1))
                .body("name", equalTo("Tiger"));
    }

    @Test
    public void getDetails() {

        String response = given()
                .contentType(ContentType.JSON)
                .queryParam("id", 1)
                .when()
                .get("https://petstore.swagger.io/v2/pet/{id}")
                .then()
                .statusCode(200)
                .statusLine("HTTP/1.1 200 OK")
                .body("id", equalTo(1))
                .extract().asPrettyString();
        System.out.println(response);

    }

    @Test
    public void putdetails() {

        String data = "'{\n" +
                "  \"id\": 1,\n" +
                "  \"category\": {\n" +
                "    \"id\": 0,\n" +
                "    \"name\": \"string\"\n" +
                "  },\n" +
                "  \"name\": \"Jaguar\",\n" +
                "  \"photoUrls\": [\n" +
                "    \"string\"\n" +
                "  ],\n" +
                "  \"tags\": [\n" +
                "    {\n" +
                "      \"id\": 0,\n" +
                "      \"name\": \"string\"\n" +
                "    }\n" +
                "  ],\n" +
                "  \"status\": \"available\"\n" +
                "}'";
        String response = given()
                .contentType(ContentType.JSON)
                .body(data)
                .when()
                .put("https://petstore.swagger.io/v2/pet")
                .then()
//                .statusCode(400)
//                .statusLine("HTTP/1.1 400 Bad Request")
                .body("name", equalTo("Jaguar")).extract().asPrettyString();
        System.out.println(response);
    }


    @Test
    public void deleteDetails() {
        String responses = given()
                .spec(requestSpecification)
                .pathParams("id", 1)
                .when()
                .delete("https://petstore.swagger.io/v2/pet/1")
                .then()
                .spec(responseSpecification)
                .extract()
                .asPrettyString();
        System.out.println(responses);
    }


    }

