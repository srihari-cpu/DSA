package abstraction;

public class Daughter extends Parent {
    Daughter(int age){
        super(age);
    }
    @Override
    public void career() {
        System.out.println("I am going to be docter");
    }

    @Override
    public void parter() {
        System.out.println("I love Iron man");
    }
}
