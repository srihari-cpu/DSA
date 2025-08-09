package accenture;

import java.util.Scanner;

public class SumOfPrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("--->"+sum(n));
    }
    public static int sum(int n){
        int sum = 0;
        for(int i =1;i<=n;i++){
            int count = 0;
            for(int j=1;j<=n;j++){
                if(i%j==0){
                    count++;
                }
            }
            if(count == 2){
                System.out.print(i + " + ");
                sum += i;
            }

        }
        return sum;
    }
}
