package array;

import java.util.Arrays;

public class COunt012 {
    public static void main(String[] args) {
        int[] arr = {2,1,0,2,1,0,0,1,2};
//        sort(arr);
        System.out.println(Arrays.toString(sortArr(arr)));
    }
    public static int[] sortArr(int[] arr) {
        int i = 0;
        int m = 0;
        int l = arr.length - 1;
        while (i <= l) {
            if(arr[i] == 0){
                int temp = arr[i];
                arr[i] = arr[m];
                arr[m] = temp;
                i++;
                m++;
            } else if (arr[i] == 1) {
                i++;
            } else if (arr[i] == 2) {
                int temp = arr[i] ;
                arr[i] = arr[l];
                arr[l] = temp;
                l--;
            }
        }
        return arr;
    }

    public static void sort(int[] arr){
        int zeros = 0;
        int ones = 0;
        int twos = 0;
        for(int i =0;i<arr.length;i++){
            if(arr[i] == 0){
                zeros++;
            }else if (arr[i] == 1){
                ones++;
            }else {
                twos++;
            }
        }
        System.out.println("Zeros are : "+zeros+"\nOnes are : "+ones+"\nTwos are : "+twos);
    }
}
