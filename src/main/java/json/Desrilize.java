package json;



import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.List;

public class Desrilize {
    public static void main(String[] args) {

        List<User> us=new ArrayList<>();
        us.add(new User(2,"amana","aman@gmisl.com"));
        User student = new User(1, "Janavi", "janavi@gmail.com");

        Gson gson = new Gson();
        String json = gson.toJson(student);
        System.out.println("Serialized JSON: " + json);


        String json1="{\"id\":1,\"name\":\"Janavi\",\"gmail\":\"janavi@gmail.com\"}";
        Gson gson1=new Gson();
        User user=gson1.fromJson(json1,User.class);
        System.out.println("Desrilize Data : " +user);

    }
}
