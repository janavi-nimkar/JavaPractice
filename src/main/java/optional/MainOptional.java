package optional;

import java.util.Optional;

public class MainOptional {
    public static void main(String[] args) {
        int its[]={1,2,3,4,5};
        IntService service=new IntService();
//        double avg= service.average(its);
//        System.out.println(avg);
        Optional<Double> optionalDouble =service.averageOpt(its);
        System.out.println(optionalDouble.get());
    }
}
