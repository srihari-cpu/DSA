package abstraction;

public class Main {
    public static void main(String[] args) {
        Son s = new Son(23);
        s.career();
        System.out.println(s.age);
        Parent.hello();
        Daughter d = new Daughter(12);
        d.career();
    }
}
