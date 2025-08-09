package oneFiftyNotOut;

import java.util.Arrays;

public class TwoSum {
    public static void main(String[] args){
        int[] nums = {5,5};
        int target = 10;
        System.out.println(Arrays.toString(twoSum(nums,target)));
    }
    public static int[] twoSum(int[] arr,int sum){
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==sum){
                    int[] res = {i,j};
                    return res;
                }
            }
        }
        return null;
    }
}
