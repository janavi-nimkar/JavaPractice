package Pojo;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.path.json.JsonPath;

public class EmployeeTest {
    public static void main(String[] args) throws JsonProcessingException {
        Employee emp = new Employee();
        emp.setName("Janavi");
        emp.setAge(20);

        RestAssured.baseURI = "https://reqres.in";
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(emp);

        System.out.println(json);

        Employee emp1 =
                mapper.readValue(json, Employee.class);

        System.out.println("Deserialized Employee:");
        System.out.println(emp1);

    }
}
//
//        Response response =
//                                                RestAssured
//                                                        .given()
//                                                        .contentType(ContentType.JSON)
//                                                        .body(emp)
//                                                        .when()
//                                                        .post("/api/users");
//
//        System.out.println("Status Code : " + response.getStatusCode());
//        System.out.println("Response JSON");
//        response.prettyPrint();

        // deserialization - extract data from response
//        JsonPath jsonPath = response.jsonPath();
//        Employee employeeResponse = jsonPath.getObject("data", Employee.class);
//
//        System.out.println("\nDeserialization:");
//        if (employeeResponse != null) {
//            System.out.println(employeeResponse);
//            System.out.println("Name: " + employeeResponse.getName());
//            System.out.println("Age: " + employeeResponse.getAge());
//        } else {
//            System.out.println("ERROR: Failed to deserialize employee");
//        }
//--------------------------------?e


//    }


