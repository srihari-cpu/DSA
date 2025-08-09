package interfaces.extendsDemo2.extendsDemo;

public class Main implements B {
    @Override
    public void greet() {
        System.out.println("Greet");
    }


    public static void main(String[] args) {
         Main a = new Main();
         a.fun();
         a.greet();
    }
}
