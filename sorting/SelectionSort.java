package sorting;

import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int nums[]={3,6,2,9,1,5};
        System.out.println(Arrays.toString(nums));
        selectionSort(nums);
        System.out.println(Arrays.toString(nums));
    }
    public static int[] selectionSort(int[] nums){
        int minIdx=-1;
        for(int i=0;i<nums.length-1;i++){
            minIdx=i;
            for(int j=i;j<nums.length;j++){
                if(nums[minIdx]>nums[j]) {
                    minIdx = j;
                }
            }
            int temp=nums[minIdx];
            nums[minIdx]=nums[i];
            nums[i]=temp;
            System.out.println(Arrays.toString(nums));
        }
        return nums;
    }
}
