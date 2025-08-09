package recursion;

public class DigitSum {
    public static void main(String[] args) {
        System.out.println(sum(1342));
        System.out.println(product(505));
    }
    public static int sum(int n){
        if(n==0){
            return 0;
        }
        return sum(n/10) + (n%10);
    }
    public static int product(int n){
        if(n%10==n){
            return n;
        }
        return (n%10) * product(n/10);
    }
}
