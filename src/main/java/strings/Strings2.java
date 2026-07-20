package strings;

public class Strings2 {
    public static void main(String[] args) {
        String str=" Hyderabad ";
        String str2="Pune";
        String str3="hyderabad";
        str.trim();
//        System.out.println(str.indent());
//        System.out.println(str.startsWith("r")) ;
        System.out.println(str.trim());
        System.out.println(str);
        System.out.println(str.length());
        System.out.println(str2.isEmpty());
        System.out.println(str.indexOf("y"));
        System.out.println(str.lastIndexOf("hyderabad"));
        System.out.println(str+str2);
        System.out.println(str3.isEmpty());
        System.out.println(str.compareTo(str3));
        System.out.println(str.equalsIgnoreCase(str3));
    }
}
