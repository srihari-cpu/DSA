package array.striver;

import java.util.ArrayList;
import java.util.Arrays;

public class Intersection {
    public static void main(String[] args) {
//        ArrayList<Integer> a = new ArrayList<>();
//        a.add(1);
//        a.add(2);
//        a.add(2);
//        a.add(3);
//        a.add(3);
//        a.add(4);
//        a.add(5);
//        a.add(6);
//        ArrayList<Integer> b = new ArrayList<>();
//        b.add(2);
//        b.add(3);
//        b.add(3);
//        b.add(5);
//        b.add(6);
//        b.add(6);
//        b.add(7);

        int[] arr1 = {1,2,2,3,3,4,5,6};
        int[] arr2 = {2,3,3,5,6,6,7};
        System.out.println(Arrays.toString(intersection(arr1,arr2)));


    }
    public static int[] intersection(int[] arr1,int[] arr2){
        ArrayList<Integer> res = new ArrayList<>();
        int i =0;
        int j = 0;
        while(i<arr1.length && j < arr2.length){
            if(arr1[i] < arr2[j]){
                i++;
            }else if (arr1[i] > arr2[j]){
                j++;
            }else{
                res.add(arr1[i]);
                i++;
                j++;
            }
        }
        int[] ans = new int[res.size()];
        int s =0;
        for(int val : res){
            ans[s] = val;
            s++;
        }
        return ans;
    }
}
