package strings;

public class StringBufferEx {
    public static void main(String[] args) {
        String str = "Janavi";
        StringBuffer sb=new StringBuffer(str);
        sb.delete(4,5);
        sb.insert(4,"v");
        sb.append(" Mimkar");
        sb.append("Good Girl");
        sb.replace(7,8,"N");
        sb.lastIndexOf("Janavi");
        sb.substring(2);
        System.out.println(sb);
        System.out.println(sb.length());
        sb.reverse();
        sb.reverse();
        System.out.println(sb);
        System.out.println(sb.capacity());
    }
}