package optional;

import java.util.Optional;

public class optionalC {
    public static void main(String[] args) {
        String[] str=new String[10];
        str[5]="Janavi";

        Optional <String> ob=Optional.ofNullable(str[5]);
        if(ob.isPresent()){
//            String s= str[4].toLowerCase();
            System.out.println(ob.get());
        }else{
            System.out.println(str[4]);
        }
    }
}
