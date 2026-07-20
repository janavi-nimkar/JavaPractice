package json;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Object {
    public static void main(String[] args) {
        ObjectMapper objectMapper = new ObjectMapper();

        ObjectClass obj = new ObjectClass("Janavi", 1);
        ObjectClass obj1=new ObjectClass("Tanavi",2);

        try {
            // serialize the object to JSON
            String jsonString = objectMapper.writeValueAsString(obj);
            System.out.println("Serialized JSON: " + jsonString);


            // desirialize
            ObjectClass deserializedObj = objectMapper.readValue(jsonString, ObjectClass.class);
            System.out.println("Deserialized Object: " + deserializedObj);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
