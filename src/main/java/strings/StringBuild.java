package strings;
public class StringBuild {
    public static void main(String[] args) {
        // 1. Creating appending strings
        StringBuilder sb2=new StringBuilder();
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");
        System.out.println("After append: " + sb.toString());

        // Inserting a string
        sb.insert(6, "Beautiful ");
        System.out.println("After insert: " + sb.toString());

        // Deleting a portion of the string
        sb.delete(6, 16);
        System.out.println("After delete: " + sb.toString());

        //Replacing a portion of the string
        sb.replace(6, 11, "Universe");
        System.out.println("After replace: " + sb.toString());

        //Reversing the string
        sb.reverse();
        System.out.println("After reverse: " + sb.toString());

        //Capacity and Length
        System.out.println("Capacity: " + sb.capacity());
        System.out.println("Length: " + sb.length());

        //Converting to String
        String str = sb.toString();
        System.out.println("Converted to String: " + str);
    }
}
