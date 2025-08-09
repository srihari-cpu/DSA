package interfaces.Nestedinterface;

public class Mian implements Vamo.NestedInterface {
        @Override
    public boolean isEven(int num) {
        return ((num&1)==0);
    }
    public static void main(String[] args) {
        Mian m = new Mian();
        System.out.println(m.isEven(4));
    }
}
