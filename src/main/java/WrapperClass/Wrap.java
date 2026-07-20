package WrapperClass;

public class Wrap {
    public static void main(String[] args) {
        int a=10;
        Integer b=a;
        System.out.println(b);
        Integer i=Integer.valueOf(a);
        System.out.println(i);
        Integer j=i;
        System.out.println(j);


        Integer x =20;
        int y=x;
        Integer z=y;
        System.out.println(z);

        Integer m=new Integer(50);
        int n=m;
        int o=n;
        System.out.println(o);

    }
}
