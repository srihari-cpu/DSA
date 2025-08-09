package accenture;

public class SingleDigit {
    public static void main(String[] args) {
        System.out.println(find(5));
    }
    public static int find(int n ){
        while(n >= 10){
            if(n%2 == 0){
                n = (n-2)/2;
            }else{
                n /= 2;
            }
        }
        return n;
    }
}
