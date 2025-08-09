package sorting;

import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int nums[]={3,6,2,9,1,5};
        System.out.println("Arrays before Sort");
        System.out.println(Arrays.toString(nums));
        System.out.println();
        bubbleSort(nums);
        System.out.println();
        System.out.println("Arrays after Sort");
        System.out.println(Arrays.toString(nums));
    }
    public static int[] bubbleSort(int nums[]){
        for(int i=0;i<nums.length-1;i++){
            for(int j=0;j<nums.length-1-i;j++){
                if(nums[j]>nums[j+1]){
                    int temp=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;
                }
            }
            System.out.println(Arrays.toString(nums));
        }
        return nums;
    }
}
