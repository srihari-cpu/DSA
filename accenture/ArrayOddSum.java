package accenture;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayOddSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0 ;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        System.out.println(findOddSum(arr));
    }
    public static int findOddSum(int[] arr){
        if(arr.length ==1 || arr.length == 0){
            return arr[0];
        }
        int sum = 0;
        for(int i = 0;i<arr.length;i++){
            if(arr[i]%2 != 0){
                sum+=arr[i];
            }
        }
        return sum;
    }
}
