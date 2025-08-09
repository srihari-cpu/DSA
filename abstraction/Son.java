package abstraction;

public class Son extends Parent{

    Son(int age){
        super(age);
    }
    @Override
    public void career() {
        System.out.println("I am going to engineering");
    }

    @Override
    public void parter() {
        System.out.println("I love freefire");
    }
}
