package exception;

import java.io.*;
class M{
    void method()throws IOException{
        System.out.println("device operation working");
    }
}
class ThrowsE{

    public static void main(String args[])throws IOException{

        M m=new M();
        m.method();

        System.out.println(" Executed");
    }
}
