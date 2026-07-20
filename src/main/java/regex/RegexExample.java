package regex;


import java.util.regex.*;

public class RegexExample {
    public static void main(String[] args) {
        String text = "Hello, my number is 123-456-7890";
        Pattern pattern = Pattern.compile("\\d{3}-\\d{3}-\\d{4}");
        Matcher matcher = pattern.matcher(text);

        if (matcher.find()) {
            System.out.println("Phone number found: " + matcher.group());
        } else {
            System.out.println("No phone number found.");
        }
    }
}
