package oop1.staticExample;

//outer class cannot be static
public class InnerClass {

    //inner class can be static
    static class Test{
        //if you use static variable it will be updated by the other obj
        String name; //when use static o/p manideep & manideep
        Test(String name){
            this.name = name;
        }
    }

    public static void main(String[] args) {
        Test a = new Test("srihari");
        Test b = new Test("manideep");
        //System --> class
        // out --> static  reference variable of object PrintStream
        //println is the static method
        System.out.println(a.name);
        System.out.println(b.name);
    }
}
