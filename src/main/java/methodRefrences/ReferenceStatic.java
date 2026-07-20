package methodRefrences;

import annotation.Janavi;

import java.util.function.BiFunction;
//import jdk.incubator.vector.VectorOperators;
 class ReferenceStatic {
    public static void Display(){
        System.out.println("Hello World");
    }
    public static void main(String[] args) {
        Runnable ref=ReferenceStatic::Display;
        ref.run();
    }

}
