package sorting;

import java.util.Arrays;

public class InsertionSort {
    public static void main(String[] args) {
        int nums[]={3,6,2,9,1,5};
        insertionSort(nums);
        System.out.println(Arrays.toString(nums));
    }
    public static int[] insertionSort(int[] arr){
        for(int i=1;i<arr.length;i++){
            int key=arr[i];
            int j=i-1;
            while(j>=0 && arr[j]>key){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
        }
        return arr;
    }
}
