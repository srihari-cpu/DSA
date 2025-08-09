package math;

public class OddEven {
    public static void main(String[] args) {
        int n=29;
        oddEven(n);

    }
    public static void oddEven(int n){
        if((n&1)==0){
            System.out.println(n + " is Even");
        }else{
            System.out.println(n + " is Odd");
        }
    }

}
