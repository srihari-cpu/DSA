package sorting;

import java.util.Arrays;

public class QuickSort {
    public static void main(String[] args) {
        int nums[]={3,6,2,9,1,5};
//        quickSort(nums,0,nums.length-1);
//        System.out.println(Arrays.toString(nums));

//        kunalQuickSort(nums,0,nums.length-1);
//        System.out.println(Arrays.toString(nums));
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));
    }

    static void kunalQuickSort(int[] arr,int low,int high){
        if(low>=high){
            return;
        }
        int s=low;
        int e=high;
        int m=s+(e-s)/2;
        int pivot = arr[m];
        while(s<=e){
            while(arr[s]<pivot){
                s++;
            }
            while (arr[e]>pivot){
                e--;
            }
            if(s<=e){
                int temp = arr[s];
                arr[s] = arr[e];
                arr[e] = temp;
                s++;
                e--;
            }
        }
        kunalQuickSort(arr,low,e);
        kunalQuickSort(arr,s,high);
    }

    public static void quickSort(int[] nums, int low, int high) {
        if(low<high){
            int pi=partation(nums,low,high);
            quickSort(nums,low,pi-1);
            quickSort(nums,pi+1,high);
        }
    }
    public static int partation(int[] nums,int low,int high){
        int pivot=nums[high];
        int i=low-1;
        int temp;
        for(int j=low;j<high;j++){
            if(nums[j]<pivot){
                i++;
                temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
            }
        }
        temp=nums[i+1];
        nums[i+1]=nums[high];
        nums[high]=temp;
        return i+1;
    }

}
