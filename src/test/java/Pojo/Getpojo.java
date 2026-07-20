package Pojo;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import json.User;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class Getpojo {
    @Test
    public void testGetUser() { {

            RestAssured.baseURI = "https://localhost:7273/api/users";

            Response response = given()
                    .contentType(ContentType.JSON)
                    .when()
                    .get()
                    .then()
                    .statusCode(200)
                    .extract()
                    .response();

            User1 us = response.as(User1.class);
            System.out.println("Deserialized User: " + us);

            Assert.assertEquals(User1.getId(), 1, "Id is matching");
            Assert.assertEquals(User1.getName(), "Janavi", "Names matches");

        }
    }
    }
