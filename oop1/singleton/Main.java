package oop1.singleton;

public class Main {
    public static void main(String[] args) {
        Singleton obj1 = Singleton.getInstance();
        Singleton obj2 = Singleton.getInstance();
        Singleton obj3 = Singleton.getInstance();

        obj1.name="srihari"; //pointing to same obj
        obj2.name="srikanth"; //pointing to same obj modify the prevoius one
        System.out.println(obj1);
        System.out.println(obj1.name);
        System.out.println(obj2.name);
        System.out.println(obj2);
        System.out.println(obj3);

        //all the objects are pointing to the single object
    }
}
