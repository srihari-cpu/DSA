package tcsNqt;

import java.util.Scanner;

public class SumOfNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s = sc.nextInt();
        int e = sc.nextInt();
        sum(s,e);
    }
    public static void sum(int s,int e){
        if(s<0 || e > 9999 || s>e){
            System.out.println("Invalid input");
            return;
        }
        int sum = 0;
        for(int i=s;i<=e;i++){
            sum +=i;
        }
        //formula (n * ( n + 1)) / 2; to get sum of first n number;
        // int total = ((e*(e+1))/2) - ((s*(s+1))/2) + s;
//        System.out.println(total);
        System.out.println(sum);

    }
}
