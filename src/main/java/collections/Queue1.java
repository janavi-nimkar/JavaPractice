package collections;

import java.util.*;

public class Queue1 {
    public static void main(String[] args) {

//        Queue<String> q = new LinkedList<>();
//        q.offer("5");
//        q.offer("7");
//        q.offer("2");
//        q.add("3");
//        System.out.println("Adding Element"+q.add("4"));
//        System.out.println(q);
//        System.out.println(q.poll());
//        q.remove("7");
//        System.out.println(q);
//        System.out.println(q.peek());
//        System.out.println(q.poll());
//        System.out.println(q.hashCode());


//        Iterator it = q.iterator();
//        while (it.hasNext()) {
//            System.out.println(it.next());
//        }
         //------------------------------------------
//
//        Queue<Integer> q2 = new PriorityQueue<>();
//        q2.offer(3);
//        q2.offer(4);
//        q2.offer(5);
//        q2.add(6);
//        q2.add(7);
//        System.out.println(q2);
//        System.out.println("Removing "+q2.poll());
//        System.out.println("Removing "+q2.remove());
//        System.out.println(q2);
//        System.out.println(q2.peek());
//        System.out.println(q2.element());
//        System.out.println("==========");
//        Iterator<Integer> it=q2.iterator();
//        while (it.hasNext()) {
//            System.out.println(it.next());
//        }

        //=====================================================

        Deque<Integer> d=new ArrayDeque<>();
        d.addFirst(3);
        d.offerFirst(4);
        d.offer(5);
        d.add(5);
        d.addLast(6);
        d.offerLast(9);
        System.out.println(d);
        System.out.println(d.peekFirst());
        System.out.println(d.peekLast());
        System.out.println(d.removeFirst());
        System.out.println(d.pop());
        System.out.println(d.removeLast());
        System.out.println(d.poll());


    }
}