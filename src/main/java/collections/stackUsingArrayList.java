package collections;

import java.lang.reflect.Type;
import java.util.ArrayList;

public class stackUsingArrayList {
    private ArrayList<Type> stacklist;

    public void StackUsingArrayList() {
        stacklist = new ArrayList<>();
    }

    public boolean isEmpty() {
        return stacklist.isEmpty();
    }
    public void push(Type data) {
        stacklist.add(data);
    }
    public Type pop() {
        if(isEmpty()){
            System.out.println("Stack is empty");
            return null;
        }
        return stacklist.remove(stacklist.size()-1);
    }
}
