package collections;


import java.util.Stack;

public class Stack1 {
    public static void main(String[] args) {
          Stack<String> stack = new Stack<>();
          stack.push("Janu");
          stack.push("Feb");
          stack.push("Mar");
          stack.push("Apr");
          System.out.println(stack);
          System.out.println(stack.peek());
          System.out.println(stack.indexOf("Apr"));
          for (String s : stack) {
              System.out.println(s +""+ stack.search(s));
          }
          System.out.println(stack.pop());
          System.out.println(stack);


          System.out.println(stack.peek());
          System.out.println(stack);

          System.out.println(stack.search("Janu"));
          System.out.println(stack.search(30));

          System.out.println(stack.isEmpty());


    }
}
