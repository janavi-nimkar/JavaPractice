package Enum;

import annotation.Test;

enum Directions{EAST,WEST,NORTH,SOUTH};

public class EnumExample {
//    enum directons{EAST,WEST,NORTH,SOUTH};

    public static  void main(String[] args) {
        int i=5;
        Directions di=Directions.SOUTH;
        System.out.println(di.equals(Directions.SOUTH));
        System.out.println(di);
        Directions[] d = Directions.values();
        System.out.println(d[1]);
        System.out.println(di.hashCode());
        for(Directions d2:d){
            System.out.println(d2+":"+d2.ordinal());
        }


//        @Data(name="login")
//                public object[][] cretedat(){
//            return object[][]{
//                {},{},
//            }

//        @Test(dataprovide="login")
//                public void Logindata(){
//            driver.geby("");
//        }


    }
}
