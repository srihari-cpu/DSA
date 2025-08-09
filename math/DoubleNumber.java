package math;

public class DoubleNumber {
    public static void main(String[] args) {
        int n=4;
        System.out.println("The Double of "+n+" is "+doubeTheNumber(n));
        System.out.println("The Half of "+n+" is "+halfTheNumber(n));
    }
    public static int doubeTheNumber(int n){
        return n<<1;
    }
    public static int halfTheNumber(int n){
        return n>>1;
    }
}
