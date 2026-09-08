package annotation;


import java.lang.reflect.Method;

@REv(name = "Janavi")
public class Main {
    public static void main(String[] args) {
        Class<TryCust> Clazz = TryCust.class;
        Method[] methods = Clazz.getDeclaredMethods();
        Class<MyNewAnno> Obj = MyNewAnno.class;

        if(TryCust.class.isAnnotationPresent(MyAnno.class)){
            System.out.println(Clazz);

        }
        MyNewAnno ma = Clazz.getAnnotation(Obj); // Applied.class.getAnnotation
        System.out.println(ma.level());
//        if(Clazz.isAnnotationPresent(MyAnno.class)){
//            System.out.println(Clazz);
//
//        }

        for (Method method: methods){
            System.out.println(method);
            System.out.println(method.isAnnotationPresent(Obj));
            if(method.isAnnotationPresent(Obj)){//we can use MyNewAnno.class here directly too
                System.out.println("Requirement successful");
            }
            MyNewAnno mna = method.getAnnotation(MyNewAnno.class);
            System.out.println(mna.priority());
        }
    }
}
