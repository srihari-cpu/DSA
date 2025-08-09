package oop1.staticExample;

import java.util.stream.StreamSupport;

public class StaticBlock {
    static int a = 2;
    static int b;

    static {
        System.out.println("This is a Static block");
        b = a*5;
    }

    public static void main(String[] args) {
        StaticBlock obj1 = new StaticBlock();
        System.out.println(StaticBlock.a + " "+ StaticBlock.b);
        StaticBlock.b +=3;
        System.out.println(StaticBlock.a + " "+ StaticBlock.b);

        StaticBlock obj2 = new StaticBlock();
        System.out.println(StaticBlock.a + " "+StaticBlock.b);

    }
}
