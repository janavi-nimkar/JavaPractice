package json;// ExampleJson.java
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class UserExample {
    public static void main(String[] args) {
        List<User> users = new ArrayList<>();
        users.add(new User(1, "Janavi", "j@gmail.com"));
        users.add(new User(2, "Tanavi", "t@gmail.com"));

        Gson gson = new Gson();

        // serialize the list of users to JSON
        String json = gson.toJson(users);
        System.out.println("Serialized JSON: " + json);

        // deserialize JSON  to List
        String data="[{\"id\":1,\"name\":\"Janavi\",\"gmail\":\"j@gmail.com\"},{\"id\":2,\"name\":\"Tanavi\",\"gmail\":\"t@gmail.com\"}]";
        Type userListType = new TypeToken<List<User>>(){}.getType();
        List<User> deserializedUsers = gson.fromJson(data, userListType);
        System.out.println("Deserialized :" + deserializedUsers);

        User us1=new User();
        us1.setId(3);
        us1.setName("Manavi");
        us1.setGmail("m@gmail.com");

        Gson gs1=new Gson();
        String json1=gs1.toJson(us1);
        System.out.println(json1);

        String data1="{\"id\":3,\"name\":\"Manavi\",\"gmail\":\"m@gmail.com\"}";
        User des=gson.fromJson(data1, User.class);
        System.out.println(des);
    }
}
