package Interface;


//import java.lang.classfile.Interfaces;

class polygon{
    public static void main(String args[]){
        Square square = new Square();
        Rectangle rectangle = new Rectangle();
        circle circle = new circle();
        square.area(4,4);
        rectangle.area(5,5);
        circle.area(5,5);

    }
}

interface polygon11{
     abstract void area(int a, int b);
}
class Square implements polygon11{

    @Override
    public void area(int a, int b) {
        System.out.println(a*b);
    }
}
class Rectangle implements polygon11{
    @Override
    public void area(int a,int b){
        System.out.println(a*b);
    }

}
class circle implements polygon11{
    @Override
    public void area(int a, int b) {
        System.out.println(3.14*a*b);
    }

}