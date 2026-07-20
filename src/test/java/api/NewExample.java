package api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.equalTo;

public class NewExample {

    @Test
    public void postdetails() {
        RestAssured.baseURI="";
        String data = "[{\n" +
                "    \"name\": \"pooja\",\n" +
                "    \"job\": \"ui designer\",\n" +
                "    \"id\": \"939\",\n" +
                "    \"createdAt\": \"2024-09-29T16:16:00.902Z\"\n" +
                "}]";
        given()
                .contentType(ContentType.JSON)
                .body(data)
                .when()
                .post("https://reqres.in/api/users")
                .then()
                .statusCode(201)
                .statusLine("HTTP/1.1 201 Created")
//                .body("id", equalTo("939"))
                .body("id",equalTo("939"))
                .body("name", equalTo("pooja"));

    }
        @Test
        public void getDetails () {
            String endpoint="http://reqres.in/api/users?page=2";
            String response = given()
                    .contentType(ContentType.JSON)
//                    .pathParams("id", 7)
                    .when()
                    .get(endpoint)
                    .then()
                    .statusCode(200)
                    .body("name",equalTo(null)).toString();
//                    .statusCode(200)
//                    .statusLine("HTTP/1.1 200 OK")

            System.out.println(response);

        }
            @Test
            public void putdetails() {

                String data = "[{\n" +
                        "    \"name\": \"pooja\",\n" +
                        "    \"job\": \"graphic\",\n" +
                        "    \"updatedAt\": \"2024-09-29T18:13:38.426Z\"\n" +
                        "}]";
                given()
                        .contentType(ContentType.JSON)
                        .body(data)
                        .when()
                        .put("https://reqres.in/api/users/2")
                        .then()
                        .statusCode(200)
                        .statusLine("HTTP/1.1 200 OK")
//                        .body("id", equalTo(939))
//                        .body("name", equalTo(" pooja"))
                        .body("job", equalTo("graphic"));


            }
                @Test
                public  void getdetailsss(){
                    String endpoint="https://reqres.in/api/users?page=2";
                    String response= given()
                            .contentType(ContentType.JSON)
                            .when()
                            .get(endpoint)
                            .then()
                            .statusCode(200)
                            .statusLine("HTTP/1.1 200 OK")
                            .toString();
                    System.out.println(response);

                }
            }


