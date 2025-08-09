package array;

import java.util.ArrayList;

public class CountPairs {
    public static void main(String[] args) {
        int[] arr = {1,1,1,1};
        int target = 2;
        ;
        System.out.println(numberOfPairs(arr,target));
    }
    public static int numberOfPairs(int[] arr,int target){
        int count = 0;
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j] == target){
                    count++;
                }
            }
        }
        return count;
    }
}
