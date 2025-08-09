package accenture;

import java.util.ArrayList;
import java.util.Arrays;

public class ShiftFront {
    public static void main(String[] args) {
        // 4 5 1 2 3
        // 1 2 3 4 5
        // 3
        int[] arr = {4,5,1,2,3};
        int n = 3;
        int[] res = mm(arr,n);
        System.out.println(Arrays.toString(res));
    }
    public static int[] mm(int[] arr,int n){
        int[] res = new int[arr.length];
        int s = 0;
        int e = 0;
        for(int i = n;i<arr.length;i++){
            res[s] = arr[i];
            s++;
        }
        for(int i=0;i<n;i++){
            res[arr.length-n+i]=arr[i];
        }
        return res;
    }
}
