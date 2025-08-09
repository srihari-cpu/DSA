package interfaces;

public class NiceCar {

    private Engine engine;
    private Media player = new CDPlayer();

    NiceCar(){
        this.engine = new ELectrinEngine();
    }
    NiceCar(Engine engine){
        this.engine = engine;
    }
    void start(){
        engine.start();
    }
    void stop(){
        engine.stop();
    }
    void musicStart(){
        player.start();
    }
    void musicStop(){
        player.stop();
    }
    void upgradeEngine(Engine engine){
        this.engine = engine;
    }
}
