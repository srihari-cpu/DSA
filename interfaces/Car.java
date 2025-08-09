package interfaces;

public class Car implements Engine,Brake{
    @Override
    public void brake() {
        System.out.println("I brake ike a noramal car");
    }

    @Override
    public void start() {
        System.out.println("I start ike a noramal car");
    }

    @Override
    public void stop() {
        System.out.println("I stop ike a noramal car");
    }

    @Override
    public void acc() {
        System.out.println("I accelerate ike a noramal car");
    }
}
