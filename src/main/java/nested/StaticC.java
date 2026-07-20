package nested;

public class StaticC {
    static int data=60;
    static class Inner{
        void main(){
            System.out.println(data);
        }
    }
    public static void main(String[] args) {
        StaticC.Inner obj=new StaticC.Inner();
        obj.main();
    }
}

//class StaticInner {
//    static int x=100;
//
//    static class Inner{
//        void main(){
//
//            System.out.println(x);
//        }
//    }
//    public static void main(String[] args) {
//        StaticInner.Inner obj= new StaticInner.Inner();
//        obj.main();
//    }
//}