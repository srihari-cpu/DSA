package stack;

public class StackMain {
    public static void main(String[] args) throws Exception{
        CustomStack customStack = new CustomStack();
        customStack.push(12);
        customStack.push(54);
        customStack.push(5);
        System.out.println(customStack.pop());
        System.out.println(customStack.pop());
        System.out.println(customStack.pop());
        System.out.println(customStack.peek());
        System.out.println(customStack.isEmpty());
        System.out.println(customStack.isFull());
    }
}
