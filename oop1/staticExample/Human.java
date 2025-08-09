package oop1.staticExample;

public class Human {
    String name;
    int age;
    boolean married;
    static long population;

    static void message(){
//        System.out.println(this.age); cannot use this over static
    }

    Human(String name,int age,boolean married){
        this.name = name;
        this.age = age;
        this.married = married;
        Human.population += 1;
    }

}
