package collections;

public class Stackclass {
    public static void main(String[] args) {
       Stack stack = new Stack();
       stack.push(10);
       stack.push(20);
       stack.push(30);
       stack.push(40);
       System.out.println(stack.pop());
       stack.display();
//       System.out.println(stack);
    }
}
class Stack {
    int stack[]=new int[5];
    int top=0;
    public void push(int x) {
        stack[top]=x;
        top++;
    }
    public int pop() {
        int data;
        data=stack[top-1];
        stack[top-1]=0;
        return data;
    }
    public int peek() {
        int data;
        data=stack[top-1];
        stack[top]=0;
        return data;
    }
    public void display() {
        for(int n : stack) {
            System.out.print(n+" ");
        }
    }
}

