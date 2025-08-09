package array;

import java.util.Arrays;

public class MergeTwoSortedArray {
    public static void main(String[] args) {
        int[] arr1 = {1,2,5,9};
        int[] arr2 = {3,4,5,6,9};
        //res = 1,2,3,4,5,5,6,9,9
        System.out.println(Arrays.toString(merge(arr1,arr2)));
    }
    public static int[] merge(int[] arr1,int[] arr2){
        int n = arr1.length;
        int m = arr2.length;
        int[] res = new int[n + m];
        int f = 0, s = 0 ,k = 0;
        while(f < n && s < m){
            if(arr1[f]<arr2[s]){
                res[k] = arr1[f];
                f++;
            }else{
                res[k] = arr2[s];
                s++;
            }
            k++;
        }
        while(f < n){
            res[k] = arr1[f];
            f++;
            k++;
        }
        while(s < m){
            res[k] = arr2[s];
            s++;
            k++;
        }
        return res;
    }
}
