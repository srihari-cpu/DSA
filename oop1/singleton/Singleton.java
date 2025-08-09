package oop1.singleton;

public class Singleton {
    String name;
    private Singleton(){

    }
    private static Singleton instance;
    public static Singleton getInstance(){
        if(instance == null){
            instance = new Singleton();
        }
        return instance;
    }
}
