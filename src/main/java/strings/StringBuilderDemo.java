package strings;

public class StringBuilderDemo {
    public static void main(String[] args) {
        StringBuilder s1 = new StringBuilder("Welcome ");

        s1.append("Epam ");
        s1.delete(3,4);
        s1.insert(3,"c");
        s1.append(" Systems");
        s1.replace(7,8," ");
        System.out.println(s1);
        System.out.println(s1.lastIndexOf("Epam"));
        System.out.println(s1.substring(2,8));
        System.out.println(s1.length());
        s1.reverse();
        s1.reverse();
        System.out.println(s1);
        System.out.println(s1.isEmpty());
        System.out.println(s1.charAt(2));
        System.out.println(s1.capacity());

    }

}
