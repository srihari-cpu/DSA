package interfaces.extendsDemo;

public class Main implements B{
    @Override
    public void greet() {
        System.out.println("Greet");
    }

    @Override
    public void fun() {
System.out.println("Fun");
    }
    public static void main(String[] args) {
         Main a = new Main();
         a.fun();
         a.greet();
    }
}
