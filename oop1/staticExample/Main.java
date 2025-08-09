package oop1.staticExample;

public class Main {
    public static void main(String[] args) {
//        Human srihari = new Human("Srihari",21,false);
//        System.out.println(srihari.population);
//        Human vinay = new Human("vinay",23,false);
//        System.out.println(vinay.population);

//        greet();

//        fun();

        Main obj = new Main();
        obj.fun2();
    }

    static void fun(){
        System.out.println("static fun function");

        //greet();//you cannot use this because it refers to instanes
//        but the function you are using it in  does not depend on instance

        //you cannot access the non-static stuff without reference their instance in static context
        Main obj = new Main();
        obj.greet();
    }

    void fun2(){
        greet();
    }

    void greet(){
//        fun(); //you cna use the tatic function inside the non-static method
        System.out.println("Hai Hello");
    }
}
