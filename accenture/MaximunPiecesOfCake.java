package accenture;

public class MaximunPiecesOfCake {
    public static void main(String[] args) {
        int cuts = 3;//3 --> 7 , 100 -->5051
        System.out.println(numberOfPieces(cuts));
    }
    public static int numberOfPieces(int n){
        int ans = (n*(n+1))/2;
        ans += 1;
        return ans%1000000007;
    }
}
