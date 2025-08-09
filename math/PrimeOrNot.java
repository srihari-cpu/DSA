package math;

public class PrimeOrNot {
    public static void main(String[] args) {
        int num = 13;
        for(int i=1;i<=num;i++) {
            if(isPrime(i)){
            System.out.println(i + " True");
            }
        }
    }
    public static boolean isPrime(int num){
        if(num == 0 || num == 1){
            return false;
        }
        for(int i=2;i<num;i++){
            if(num%i == 0){
                return false;
            }
        }
        return true;
    }
}
