package interfaces;

public class Main {
    public static void main(String[] args) {
//        Car c = new Car();
//        c.start();
//        c.acc();
//        c.brake();
//        c.stop();

        NiceCar car = new NiceCar();
        car.start();//default electric engine
        car.musicStart();
        car.upgradeEngine(new PowerEngine());
        car.start();
    }
}
