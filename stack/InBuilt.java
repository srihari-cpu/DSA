package stack;

import java.util.*;

public class InBuilt {
    public static void main(String[] args){
//        Stack<Integer> stack = new Stack<>();
//        stack.push(34);
//        stack.push(23);
//        stack.push(45);
//        stack.push(65);
//        System.out.println(stack.pop());
//        System.out.println(stack.pop());
//        System.out.println(stack.peek());
//        System.out.println(stack.get(1));


//        Queue<Integer> queue = new LinkedList<>();
//        queue.add(12);
//        queue.add(54);
//        System.out.println(queue.peek());

        Deque<Integer> deque = new ArrayDeque<>();
        deque.addFirst(34);
        deque.addLast(56);
        System.out.println(deque.getFirst());
    }
}
