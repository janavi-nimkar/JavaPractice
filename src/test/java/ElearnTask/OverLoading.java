package ElearnTask;

public class OverLoading {

//    int age;
//    String name;
//    String company;

    public int view(int age){
        return age;
    }

    public String view(String name){
        return name;
    }

    public static void main(String[] args) {
        OverLoading olj= new OverLoading();
        System.out.println( olj.view(25));
        System.out.println( olj.view("Janavi"));

        Load ld=new Load();
        System.out.println(ld.view(30));
        System.out.println(ld.view("Nimkar"));
    }
}
