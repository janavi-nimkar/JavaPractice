package annotation;

//@Janavi("Ja")
public class JanaviCustom {
    @Janavi("Integrity")
    public void Moral(){
        System.out.println("Moral");
    }

    public static void main(String[] args) {
        JanaviCustom janaviCustom = new JanaviCustom();
        janaviCustom.Moral();

    }
}
