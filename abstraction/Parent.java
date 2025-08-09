package abstraction;

public abstract class Parent {
    int age;
    Parent(int age){
        this.age = age;
    }

    //connot create abstract constrctor
//     abstract Parent(){
//      }

    static void hello() {
        System.out.println("Hello");
    }
    abstract public void career();
    abstract public void parter();
}
