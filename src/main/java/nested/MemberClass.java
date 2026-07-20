package nested;

//public class MemberClass {
//    private int data=80;
//    class InnerClass{
//        void demo(){
//            System.out.println("Inside Inner Class");
//
//        }
//    }
//    public static void main(String[] args) {
//        MemberClass obj=new MemberClass();
//        MemberClass.InnerClass in =obj.new InnerClass();
//        in.demo();
//    }
//}















class MemberClass {
    class Inner{
        public void show(){

            System.out.println("Inner class show");
        }
    }
    public static void main(String args[]){
        MemberClass obj = new MemberClass();
        MemberClass.Inner in= obj.new Inner();
        in.show();
    }
}


