package ElearnTask;

interface Demo{
    int sum = 0;
    String name="Janavi";

    private int sum(){
        return sum();
    }

    static int sumto(){
        System.out.println("hihdj");
        return sumto();
    }

    default void setSumname(){}
}
;